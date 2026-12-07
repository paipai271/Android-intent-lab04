package com.example.test4;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class ToolboxActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toolbox);

        findViewById(R.id.btn_web).setOnClickListener(v -> openWebPage());
        findViewById(R.id.btn_dial).setOnClickListener(v -> openDial());
        findViewById(R.id.btn_sms).setOnClickListener(v -> openSms());
        findViewById(R.id.btn_map).setOnClickListener(v -> openMap());
        findViewById(R.id.btn_mail).setOnClickListener(v -> openMail());
        findViewById(R.id.btn_share).setOnClickListener(v -> shareText());
        findViewById(R.id.btn_settings).setOnClickListener(v -> openSettings());
    }

    private void openWebPage() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.example.com"));
        launchSafely(intent);
    }

    private void openDial() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:10086"));
        launchSafely(intent);
    }

    private void openSms() {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:10086"));
        intent.putExtra("sms_body", "你好，这是一条测试短信");
        launchSafely(intent);
    }

    private void openMap() {
        String query;
        try {
            query = URLEncoder.encode("福州市", "UTF-8");
        } catch (UnsupportedEncodingException e) {
            query = "福州市";
        }
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + query));
        launchSafely(intent);
    }

    private void openMail() {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:test@example.com"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "测试邮件");
        intent.putExtra(Intent.EXTRA_TEXT, "这是邮件正文");
        launchSafely(intent);
    }

    private void shareText() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, "这是一段要分享的文本");
        try {
            startActivity(Intent.createChooser(intent, null));
        } catch (ActivityNotFoundException e) {
            showNoAppToast();
        }
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_SETTINGS);
        launchSafely(intent);
    }

    private void launchSafely(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            showNoAppToast();
        }
    }

    private void showNoAppToast() {
        Toast.makeText(this, R.string.toast_no_app, Toast.LENGTH_SHORT).show();
    }
}
