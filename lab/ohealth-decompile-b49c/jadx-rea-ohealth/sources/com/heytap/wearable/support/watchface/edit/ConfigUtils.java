package com.heytap.wearable.support.watchface.edit;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import com.heytap.wearable.support.watchface.runtime.config.WatchFaceConfig;
import com.oplus.aiunit.vision.dp0;
import com.oplus.aiunit.vision.gp7;
import com.oplus.aiunit.vision.n75;
import com.oplus.aiunit.vision.qt9;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ConfigUtils {
    private static final String FILE_TRANSFER_WATCH_FACE = "/HeyTap/WatchFace";
    private static final String LAUNCHER_PACKAGE_NAME = "com.heytap.wearable.launcher";
    private static final String STORE_DIR_WATCH_FACE = "/WatchFace";
    private static final String TAG = "ConfigUtils";

    public static JSONObject getExtraJsonObj(WatchFaceConfig watchFaceConfig) {
        if (watchFaceConfig == null) {
            return null;
        }
        try {
            return new JSONObject(watchFaceConfig.getCurrentStyleConfig().getExtraJson());
        } catch (Exception e) {
            n75.c(TAG, "[getExtraJsonObj] " + e.getMessage());
            return null;
        }
    }

    public static String getFileTransferPath(String str) {
        return getFileTransferPath(str, null);
    }

    public static String getSdcardConfigPath(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                String str2 = context.createPackageContext(LAUNCHER_PACKAGE_NAME, 2).createDeviceProtectedStorageContext().getFilesDir().getAbsolutePath() + STORE_DIR_WATCH_FACE + "/" + str;
                SdkDebugLog.d(TAG, "[getSdcardConfigPath] path " + str2);
                return str2;
            } catch (Exception e) {
                SdkDebugLog.e(TAG, "[getSdcardConfigPath] NameNotFoundException " + e.getMessage());
            }
        }
        return null;
    }

    public static String getSdcardStyleName(String str) {
        return str + ".json";
    }

    public static WatchFaceConfig loadAssetsStyles(Context context, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStreamA;
        IOException e;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            inputStreamA = dp0.c().a(context, str);
            try {
                inputStreamReader = new InputStreamReader(inputStreamA);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            } catch (IOException e2) {
                                e = e2;
                                SdkDebugLog.e(TAG, "[loadAssetsStyles] --> " + e.getMessage());
                                qt9.a(bufferedReader, TAG);
                                qt9.a(inputStreamReader, TAG);
                                qt9.a(inputStreamA, TAG);
                                return WatchFaceConfig.getDefaultWatchFaceConfig();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            qt9.a(bufferedReader, TAG);
                            qt9.a(inputStreamReader, TAG);
                            qt9.a(inputStreamA, TAG);
                            throw th;
                        }
                    }
                    WatchFaceConfig defaultWatchFaceConfig = (WatchFaceConfig) new Gson().fromJson(sb.toString(), WatchFaceConfig.class);
                    if (defaultWatchFaceConfig == null) {
                        defaultWatchFaceConfig = WatchFaceConfig.getDefaultWatchFaceConfig();
                    }
                    qt9.a(bufferedReader, TAG);
                    qt9.a(inputStreamReader, TAG);
                    qt9.a(inputStreamA, TAG);
                    return defaultWatchFaceConfig;
                } catch (IOException e3) {
                    bufferedReader = null;
                    e = e3;
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                    qt9.a(bufferedReader, TAG);
                    qt9.a(inputStreamReader, TAG);
                    qt9.a(inputStreamA, TAG);
                    throw th;
                }
            } catch (IOException e4) {
                bufferedReader = null;
                e = e4;
                inputStreamReader = null;
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (IOException e5) {
            inputStreamReader = null;
            bufferedReader = null;
            e = e5;
            inputStreamA = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            inputStreamA = null;
        }
    }

    public static WatchFaceConfig loadSdcardStyles(Context context, String str) throws Throwable {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String strA = gp7.a(getSdcardConfigPath(context, str), getSdcardStyleName(str));
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        WatchFaceConfig watchFaceConfig = (WatchFaceConfig) new Gson().fromJson(strA, WatchFaceConfig.class);
        SdkDebugLog.d(TAG, "[loadSdcardStyles] --> watchFaceConfig " + watchFaceConfig);
        return watchFaceConfig;
    }

    public static String getFileTransferPath(String str, String str2) {
        String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + FILE_TRANSFER_WATCH_FACE + "/" + str;
        if (!TextUtils.isEmpty(str2)) {
            str3 = str3 + "/" + str2;
        }
        SdkDebugLog.d(TAG, "[getFileTransferPath] path " + str3);
        return str3;
    }
}
