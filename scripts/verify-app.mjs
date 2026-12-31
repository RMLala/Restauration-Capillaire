import fs from 'node:fs';
import vm from 'node:vm';
import assert from 'node:assert/strict';

const html = fs.readFileSync('app/src/main/assets/index.html', 'utf8');
const rootHtml = fs.readFileSync('index.html', 'utf8');
assert.equal(rootHtml, html, 'Standalone HTML and Android WebView asset must be identical.');

const scriptMatch = html.match(/<script>([\s\S]*?)<\/script>/);
assert.ok(scriptMatch, 'One inline application script must exist.');
const script = scriptMatch[1];
const start = script.indexOf('const seed=[');
const end = script.indexOf('const seedResources=[', start);
assert.ok(start >= 0 && end > start, 'Preloaded affirmation dataset must be present.');
const seedCode = script.slice(start, end);
const data = vm.runInNewContext(seedCode + '\n({seed, makeTeachingImage, TEACHING_DIAGRAMS})', { Date, Math });
assert.equal(data.seed.length, 15, 'Exactly 15 initial affirmations are expected.');
assert.equal(new Set(data.seed.map(x => x.id)).size, 15, 'Affirmation IDs must be unique.');
for (const item of data.seed) {
  assert.ok(item.image && item.image.startsWith('data:image/'), 'Missing local illustration for ' + item.id);
  assert.equal(item.imageVersion, 2, 'Illustration version missing for ' + item.id);
  assert.ok(item.imageCaption && item.imageCaption.length > 15, 'Missing image explanation for ' + item.id);
}
assert.equal(Object.keys(data.TEACHING_DIAGRAMS).length, 15, 'Each initial affirmation needs its own teaching diagram definition.');
assert.equal(new Set(data.seed.map(x => x.image)).size, 15, 'Each initial affirmation must have a distinct illustration.');
assert.ok(script.includes('Number(a.imageVersion)||0)<2'), 'Existing installations must migrate old generic illustrations.');
assert.ok(script.includes('indexedDB.open(DB_NAME,DB_VERSION)'), 'Local IndexedDB persistence must be present.');
assert.ok(script.includes('createLocalBackup(false)'), 'Automatic local snapshots must be invoked after saving.');
assert.ok(script.includes('async function backupPayload()'), 'External backup must serialize voice recordings.');
assert.ok(script.includes('dataURLToBlob(blobData)'), 'Backup import must reconstruct audio blobs.');
assert.ok(script.includes('const {blobData,...recording}=r'), 'Imported audio data URLs must be removed after Blob reconstruction.');
assert.ok(script.includes('[name=imageFile]') && script.includes('name="imageFile" type="file"'), 'Affirmation image upload must have a matching file input.');
assert.ok(script.includes('navigator.mediaDevices?.getUserMedia'), 'Voice recording capability must be present.');
assert.ok(script.includes('new MediaRecorder(mediaStream)'), 'Voice recording must use MediaRecorder.');
assert.ok(script.includes('readAsDataURL(f)'), 'Photo import must read local image files.');
assert.ok(script.includes('mergeCloudState(s)'), 'Backup restore must merge instead of replacing local data.');
assert.ok(html.toLowerCase().includes('minoxidil'), 'Complementary medical guidance must remain available.');
assert.ok(html.toLowerCase().includes('nutrition'), 'Nutrition guidance must remain available.');
assert.ok(script.includes('Jean 11:25'), 'Biblical content must remain available.');
assert.ok(html.includes('Cloud AppForge V3'), 'AppForge cloud status must be visible.');
assert.ok(html.includes('licenseStatus') && html.includes('CAPILLAIRE'), 'Pending product registration must be disclosed.');
assert.ok(!html.includes('cloudEndpoint') && !html.includes('cloudSecret'), 'The app must not request manual cloud credentials.');
assert.ok(html.includes('Made in Madagascar') && html.includes('lalainaadclick@gmail.com'), 'About and support information must be present.');
console.log('PASS: 15 individualized illustrations, local storage, snapshots, audio/photo, backup merge, and core content.');
