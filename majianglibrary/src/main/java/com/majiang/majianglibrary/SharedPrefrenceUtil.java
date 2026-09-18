package com.majiang.majianglibrary;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Created by Administrator on 2017/12/25 0025.
 */

public class SharedPrefrenceUtil {
    private static String tableName = "majiang";//文件名称

    /**
     * 保存字符串信息
     *
     * @param context
     * @param key
     * @param value
     */
    public static void saveString(Context context, String key, String value) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPre.edit();
        editor.putString(key, value);
        editor.apply();
        editor.clear();
    }

    /**
     * 获取字符串信息
     *
     * @param context
     * @param key
     * @param value_default
     * @return
     */
    public static String getString(Context context, String key, String value_default) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        String s = sharedPre.getString(key, value_default);
        return s;
    }

    /**
     * 保存Integer信息
     *
     * @param context
     * @param key
     * @param value
     */
    public static void saveInt(Context context, String key, Integer value) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPre.edit();
        editor.putInt(key, value);
        editor.apply();
        editor.clear();
        sharedPre = null;
    }

    /**
     * 获取Integer信息
     *
     * @param context
     * @param key
     * @param value_default
     * @return
     */
    public static int getInt(Context context, String key, int value_default) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        int s = sharedPre.getInt(key, value_default);
        sharedPre = null;
        return s;
    }

    /**
     * 保存boolean信息
     *
     * @param context
     * @param key
     * @param value
     */
    public static void saveBoolean(Context context, String key, boolean value) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPre.edit();
        editor.putBoolean(key, value);
        editor.apply();
        editor.clear();
    }

    /**
     * 获取boolean信息
     *
     * @param context
     * @param key
     * @param value_default
     * @return
     */
    public static boolean getBoolean(Context context, String key, boolean value_default) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        Boolean s = sharedPre.getBoolean(key, value_default);
        return s;
    }

    /**
     * 保存Long信息
     *
     * @param context
     * @param key
     * @param value
     */
    public static void saveLong(Context context, String key, long value) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPre.edit();
        editor.putLong(key, value);
        editor.apply();
        editor.clear();
    }

    public static void saveFloat(Context context, String key, float value) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPre.edit();
        editor.putFloat(key, value);
        editor.apply();
        editor.clear();
    }

    /**
     * 获取Long信息
     *
     * @param context
     * @param key
     * @param value_default
     * @return
     */
    public static long getLong(Context context, String key, long value_default) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        long s = sharedPre.getLong(key, value_default);
        return s;
    }

    public static float getFloat(Context context, String key, long value_default) {
        SharedPreferences sharedPre = context.getSharedPreferences(tableName, context.MODE_PRIVATE);
        return sharedPre.getFloat(key, value_default);
    }

}
