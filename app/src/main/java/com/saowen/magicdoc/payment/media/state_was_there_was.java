package com.saowen.magicdoc.payment.media;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/**
 * 补齐 AAR 清单中声明但缺失的 Provider 实现（com.saowen.magicdoc.payment.media.state_was_there_was），
 * 避免启动时 ActivityThread.installProvider 反射加载失败抛 ClassNotFoundException。
 * 该组件未被业务使用，仅提供空实现满足系统实例化。
 */
public class state_was_there_was extends ContentProvider {

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
