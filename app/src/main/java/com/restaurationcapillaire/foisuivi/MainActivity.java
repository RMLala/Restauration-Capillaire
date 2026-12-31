package com.restaurationcapillaire.foisuivi;
import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Base64;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import android.os.Bundle;
import android.webkit.*;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.webkit.WebViewAssetLoader;

public class MainActivity extends Activity {
 private static final int REQ_AUDIO=4101, REQ_FILE=4102, REQ_BACKUP_SAVE=4103;
 private WebView webView; private ValueCallback<Uri[]> fileCallback; private PermissionRequest pending; private byte[] pendingBackupBytes;
 private WebViewAssetLoader assetLoader;
 @Override public void onCreate(Bundle b){super.onCreate(b);
  assetLoader=new WebViewAssetLoader.Builder()
   .addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this))
   .build();
  webView=new WebView(this);setContentView(webView);
  WebSettings s=webView.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);
  s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setMediaPlaybackRequiresUserGesture(false);
  webView.addJavascriptInterface(new BackupBridge(), "NativeBackup");
  webView.addJavascriptInterface(new AuthBridge(), "NativeAuth");
  webView.setWebChromeClient(new WebChromeClient(){
   @Override public void onPermissionRequest(PermissionRequest r){runOnUiThread(()->{
    boolean audio=false;for(String x:r.getResources())if(PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(x))audio=true;
    if(!audio){r.deny();return;}pending=r;
    if(ContextCompat.checkSelfPermission(MainActivity.this,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)
     r.grant(new String[]{PermissionRequest.RESOURCE_AUDIO_CAPTURE});
    else ActivityCompat.requestPermissions(MainActivity.this,new String[]{Manifest.permission.RECORD_AUDIO},REQ_AUDIO);
   });}
   @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){
    if(fileCallback!=null)fileCallback.onReceiveValue(null);fileCallback=cb;
    try{startActivityForResult(p.createIntent(),REQ_FILE);}catch(Exception e){fileCallback=null;cb.onReceiveValue(null);Toast.makeText(MainActivity.this,"Sélection de fichier indisponible",Toast.LENGTH_SHORT).show();}return true;
   }
  });
  webView.setWebViewClient(new WebViewClient(){
   @Override public WebResourceResponse shouldInterceptRequest(WebView view,WebResourceRequest request){
    return assetLoader.shouldInterceptRequest(request.getUrl());
   }
   @Override public WebResourceResponse shouldInterceptRequest(WebView view,String url){
    return assetLoader.shouldInterceptRequest(Uri.parse(url));
   }
  });
  // HTTPS local origin enables normal, standards-based fetch() calls to the AppForge Worker.
  webView.loadUrl("https://appassets.androidplatform.net/assets/index.html");
 }
 private void sendBiometricResult(boolean success){runOnUiThread(()->{if(webView!=null)webView.evaluateJavascript("window.onNativeBiometricResult && window.onNativeBiometricResult("+success+")",null);});}
 private final class AuthBridge {
  @JavascriptInterface public boolean isAvailable(){try{FingerprintManager fm=(FingerprintManager)getSystemService(FINGERPRINT_SERVICE);return fm!=null&&fm.isHardwareDetected()&&fm.hasEnrolledFingerprints();}catch(Exception e){return false;}}
  @JavascriptInterface public void authenticateBiometric(){runOnUiThread(()->{
   if(!isAvailable()){sendBiometricResult(false);return;}
   Executor executor=getMainExecutor();
   BiometricPrompt prompt=new BiometricPrompt.Builder(MainActivity.this)
    .setTitle("Déverrouiller Restauration Capillaire")
    .setSubtitle("Confirme ton identité")
    .setNegativeButton("Utiliser le code PIN",executor,(dialog,which)->sendBiometricResult(false))
    .build();
   prompt.authenticate(new CancellationSignal(),executor,new BiometricPrompt.AuthenticationCallback(){
    @Override public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result){sendBiometricResult(true);}
    @Override public void onAuthenticationError(int errorCode,CharSequence errString){sendBiometricResult(false);}
    @Override public void onAuthenticationFailed(){sendBiometricResult(false);}
   });
  });}
 }
 @Override public void onRequestPermissionsResult(int c,String[] p,int[] r){super.onRequestPermissionsResult(c,p,r);
  if(c==REQ_AUDIO&&pending!=null){if(r.length>0&&r[0]==PackageManager.PERMISSION_GRANTED)pending.grant(new String[]{PermissionRequest.RESOURCE_AUDIO_CAPTURE});else pending.deny();pending=null;}}
 @Override protected void onActivityResult(int c,int result,Intent data){super.onActivityResult(c,result,data);
  if(c==REQ_FILE&&fileCallback!=null){Uri[] u=(result==RESULT_OK&&data!=null)?WebChromeClient.FileChooserParams.parseResult(result,data):null;fileCallback.onReceiveValue(u);fileCallback=null;}
  if(c==REQ_BACKUP_SAVE){if(result==RESULT_OK&&data!=null&&data.getData()!=null&&pendingBackupBytes!=null){try(OutputStream out=getContentResolver().openOutputStream(data.getData())){if(out==null)throw new IllegalStateException("Impossible d'ouvrir le fichier de destination");out.write(pendingBackupBytes);out.flush();Toast.makeText(this,"Sauvegarde enregistrée sur l'appareil",Toast.LENGTH_LONG).show();}catch(Exception e){Toast.makeText(this,"Échec de sauvegarde : "+e.getMessage(),Toast.LENGTH_LONG).show();}}pendingBackupBytes=null;}
 }
 private final class BackupBridge {
  @JavascriptInterface public void saveBackup(String base64,String fileName){try{byte[] bytes=Base64.decode(base64,Base64.DEFAULT);runOnUiThread(()->{pendingBackupBytes=bytes;Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT);intent.addCategory(Intent.CATEGORY_OPENABLE);intent.setType("application/json");intent.putExtra(Intent.EXTRA_TITLE,fileName==null?"restauration-capillaire-sauvegarde.json":fileName);startActivityForResult(intent,REQ_BACKUP_SAVE);});}catch(Exception e){runOnUiThread(()->Toast.makeText(MainActivity.this,"Préparation de la sauvegarde impossible",Toast.LENGTH_LONG).show());}}
 }
 @Override public void onBackPressed(){if(webView!=null&&webView.canGoBack())webView.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(fileCallback!=null)fileCallback.onReceiveValue(null);if(webView!=null){webView.loadUrl("about:blank");webView.destroy();}super.onDestroy();}
}
