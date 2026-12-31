package com.restaurationcapillaire.foisuivi;
import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends Activity {
 private static final int REQ_AUDIO=4101, REQ_FILE=4102;
 private WebView webView; private ValueCallback<Uri[]> fileCallback; private PermissionRequest pending;
 @Override public void onCreate(Bundle b){super.onCreate(b);webView=new WebView(this);setContentView(webView);
  WebSettings s=webView.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);
  s.setAllowFileAccess(true);s.setAllowContentAccess(true);s.setMediaPlaybackRequiresUserGesture(false);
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
  webView.setWebViewClient(new WebViewClient());webView.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onRequestPermissionsResult(int c,String[] p,int[] r){super.onRequestPermissionsResult(c,p,r);
  if(c==REQ_AUDIO&&pending!=null){if(r.length>0&&r[0]==PackageManager.PERMISSION_GRANTED)pending.grant(new String[]{PermissionRequest.RESOURCE_AUDIO_CAPTURE});else pending.deny();pending=null;}}
 @Override protected void onActivityResult(int c,int result,Intent data){super.onActivityResult(c,result,data);
  if(c==REQ_FILE&&fileCallback!=null){Uri[] u=(result==RESULT_OK&&data!=null)?WebChromeClient.FileChooserParams.parseResult(result,data):null;fileCallback.onReceiveValue(u);fileCallback=null;}}
 @Override public void onBackPressed(){if(webView!=null&&webView.canGoBack())webView.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(fileCallback!=null)fileCallback.onReceiveValue(null);if(webView!=null){webView.loadUrl("about:blank");webView.destroy();}super.onDestroy();}
}
