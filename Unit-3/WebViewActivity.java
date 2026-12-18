package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.*;
import android.widget.ProgressBar;
import android.widget.Toast;

public class WebViewActivity extends Activity {
 private WebView webView; private ProgressBar progress;
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_web_view);
  webView=findViewById(R.id.webView); progress=findViewById(R.id.progress);
  WebSettings settings=webView.getSettings();
  settings.setJavaScriptEnabled(true);
  webView.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request){return false;}
   @Override public void onPageStarted(WebView view,String url,android.graphics.Bitmap favicon){progress.setVisibility(View.VISIBLE);}
   @Override public void onPageFinished(WebView view,String url){progress.setVisibility(View.GONE);}
   @Override public void onReceivedError(WebView view,WebResourceRequest request,WebResourceError error){
    if(request.isForMainFrame()) Toast.makeText(WebViewActivity.this,"Page failed to load. Check internet.",Toast.LENGTH_SHORT).show();
   }
  });
  webView.setWebChromeClient(new WebChromeClient(){
   @Override public void onProgressChanged(WebView view,int newProgress){
    progress.setVisibility(newProgress<100?View.VISIBLE:View.GONE);
   }
   @Override public void onReceivedTitle(WebView view,String title){setTitle(title);}
   @Override public boolean onJsAlert(WebView view,String url,String message,JsResult result){
    new android.app.AlertDialog.Builder(WebViewActivity.this).setMessage(message)
     .setPositiveButton("OK",(d,w)->result.confirm()).setOnCancelListener(d->result.cancel()).show();
    return true;
   }
  });
  webView.loadUrl("https://www.android.com");
 }
 @Override public void onBackPressed(){
  if(webView!=null && webView.canGoBack()) webView.goBack(); else super.onBackPressed();
 }
 @Override protected void onDestroy(){
  if(webView!=null){webView.stopLoading();webView.destroy();webView=null;}
  super.onDestroy();
 }
}
