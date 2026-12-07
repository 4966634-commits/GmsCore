package com.heytap.health.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lse;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class PermissionChecker {
    static final byte FLAG_CONTENT_DELETE = 8;
    static final byte FLAG_CONTENT_INSERT = 2;
    static final byte FLAG_CONTENT_QUERY = 1;
    static final byte FLAG_CONTENT_UPDATE = 4;
    static final byte FLAG_SERVICE_CALL = 16;
    private final String TAG = PermissionChecker.class.getSimpleName();
    private Context mContext;

    public PermissionChecker(Context context) {
        this.mContext = context;
    }

    private boolean check(byte b, String str, String str2) {
        f2b.c(this.TAG, "check---flag: " + ((int) b) + ",callerPackageName: " + str);
        if (this.mContext.getApplicationInfo().packageName.equalsIgnoreCase(str)) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str2)) {
            try {
                Iterator<JsonElement> it = new JsonParser().parse(str2).getAsJsonArray().iterator();
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    String asString = asJsonObject.get("packageName").getAsString();
                    String asString2 = asJsonObject.get("sha1").getAsString();
                    byte asByte = asJsonObject.get("permission").getAsByte();
                    if (str.equalsIgnoreCase(asString) && checkCallerSha1Valid(str, Collections.singletonList(asString2)) && checkCallerPermission(b, asByte)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                f2b.g(this.TAG, e.getMessage());
                f2b.c(this.TAG, "Exception: " + e.getMessage());
            }
        }
        return false;
    }

    private boolean checkCallerPermission(byte b, byte b2) {
        f2b.c(this.TAG, "checkCallerPermission---flag: " + ((int) b) + ",permission: " + ((int) b2));
        return (b & b2) == b;
    }

    private String getCallerSHA1ByPackageName(String str) {
        f2b.c(this.TAG, "getCallerSHA1ByPackageName: " + str);
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.mContext.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String string = stringBuffer.toString();
            return string.substring(0, string.length() - 1);
        } catch (PackageManager.NameNotFoundException e) {
            f2b.g(this.TAG, e.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e2) {
            f2b.g(this.TAG, e2.getMessage());
            return null;
        }
    }

    public boolean checkCallerSha1Valid(String str, List<String> list) {
        f2b.c(this.TAG, "checkCallerSha1Valid---callerPackageName: " + str + ",sha1: " + list);
        return ((List) lse.b(list)).contains(getCallerSHA1ByPackageName((String) lse.b(str)));
    }

    public boolean checkDelete(String str, String str2) {
        return check((byte) 8, str, str2);
    }

    public boolean checkInsert(String str, String str2) {
        return check((byte) 2, str, str2);
    }

    public boolean checkQuery(String str, String str2) {
        return check((byte) 1, str, str2);
    }

    public boolean checkServiceCall(String str, String str2) {
        return check((byte) 16, str, str2);
    }

    public boolean checkSha1(String str) {
        String str2 = this.mContext.getApplicationInfo().packageName;
        return false;
    }

    public boolean checkUpdate(String str, String str2) {
        return check((byte) 4, str, str2);
    }
}
