package cz.printstock;
import android.app.Activity;import android.os.Bundle;import android.content.Intent;import android.net.Uri;import android.webkit.*;
public class MainActivity extends Activity {
 ValueCallback<Uri[]> callback; WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);web=new WebView(this);setContentView(web);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> c,FileChooserParams p){if(callback!=null)callback.onReceiveValue(null);callback=c;try{startActivityForResult(p.createIntent(),1);}catch(Exception e){callback.onReceiveValue(null);callback=null;}return true;}});web.loadUrl("file:///android_asset/index.html");}
 @Override protected void onActivityResult(int r,int s,Intent d){super.onActivityResult(r,s,d);if(r==1&&callback!=null){callback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(s,d));callback=null;}}
}