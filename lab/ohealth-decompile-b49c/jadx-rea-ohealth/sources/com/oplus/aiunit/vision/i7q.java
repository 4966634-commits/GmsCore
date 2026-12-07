package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes12.dex */
public class i7q {
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: Exception -> 0x00f6, TRY_LEAVE, TryCatch #6 {Exception -> 0x00f6, blocks: (B:42:0x00f2, B:46:0x00fa), top: B:66:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e A[Catch: Exception -> 0x011a, TRY_LEAVE, TryCatch #4 {Exception -> 0x011a, blocks: (B:54:0x0116, B:58:0x011e), top: B:64:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(String str, String str2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection;
        InputStream inputStream2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
            httpsURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setReadTimeout(60000);
            httpsURLConnection.setConnectTimeout(60000);
            httpsURLConnection.setChunkedStreamingMode(0);
            httpsURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpsURLConnection.setRequestProperty("Charset", "UTF-8");
            httpsURLConnection.setRequestProperty(FileSyncModel.ContentTypeHeader, "application/json; charset=UTF-8");
            httpsURLConnection.setRequestProperty("accept", FileSyncModel.JsonMime);
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                byte[] bytes = str2.getBytes();
                httpsURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
            }
            int responseCode = httpsURLConnection.getResponseCode();
            LogUtil.d("HttpMultipartRequest", "responseCode=" + responseCode);
            inputStream = (responseCode == 202 || responseCode == 201 || responseCode == 200) ? httpsURLConnection.getInputStream() : httpsURLConnection.getErrorStream();
        } catch (Exception e) {
            e = e;
            inputStream = null;
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
            inputStream = inputStream2;
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i = inputStream.read();
                    if (i == -1) {
                        httpsURLConnection.disconnect();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            return byteArray;
                        } catch (Exception e2) {
                            LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e2);
                            return byteArray;
                        }
                    }
                    byteArrayOutputStream.write(i);
                } catch (Exception e3) {
                    e = e3;
                    try {
                        LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e);
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e4) {
                                LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e4);
                                return null;
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream2 = inputStream;
                        inputStream = inputStream2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e5) {
                                LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e5);
                                throw th;
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (byteArrayOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    throw th;
                }
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayOutputStream = null;
            LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e);
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            inputStream2 = inputStream;
            inputStream = inputStream2;
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
    }
}
