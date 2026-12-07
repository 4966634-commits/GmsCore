package com.google.android.gms.internal.wear_companion;

import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.oplus.aiunit.vision.l22;
import java.io.EOFException;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzjzz {
    private static final char[] zza = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern zzb = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    private final String zzc;
    private final HttpUrl zzd;
    private String zze;
    private HttpUrl.Builder zzf;
    private final Request.Builder zzg = new Request.Builder();
    private final Headers.Builder zzh;
    private MediaType zzi;
    private final boolean zzj;
    private MultipartBody.Builder zzk;
    private FormBody.Builder zzl;
    private RequestBody zzm;

    public zzjzz(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.zzc = str;
        this.zzd = httpUrl;
        this.zze = str2;
        this.zzi = mediaType;
        this.zzj = z;
        if (headers != null) {
            this.zzh = headers.newBuilder();
        } else {
            this.zzh = new Headers.Builder();
        }
        if (z2) {
            this.zzl = new FormBody.Builder();
        } else if (z3) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.zzk = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    public final void zza(Object obj) {
        this.zze = obj.toString();
    }

    public final void zzb(String str, String str2) {
        if (!FileSyncModel.ContentTypeHeader.equalsIgnoreCase(str)) {
            this.zzh.add(str, str2);
            return;
        }
        try {
            this.zzi = MediaType.get(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: ".concat(String.valueOf(str2)), e);
        }
    }

    public final void zzc(Headers headers) {
        this.zzh.addAll(headers);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083 A[LOOP:2: B:43:0x007d->B:45:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzd(String str, String str2, boolean z) throws EOFException {
        String strD;
        String strReplace;
        boolean z2;
        int i;
        if (this.zze == null) {
            throw new AssertionError();
        }
        int length = str2.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str2.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1) {
                z2 = z;
                l22 l22Var = new l22();
                l22Var.k(str2, 0, iCharCount);
                l22 l22Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str2.codePointAt(iCharCount);
                    if (z2) {
                        if (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12) {
                            i = 13;
                            if (iCodePointAt2 == 13) {
                                iCodePointAt2 = i;
                            }
                        }
                    } else if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1) {
                        i = iCodePointAt2;
                        if (l22Var2 == null) {
                            l22Var2 = new l22();
                        }
                        l22Var2.R0(iCodePointAt2);
                        while (!l22Var2.c0()) {
                            byte b = l22Var2.readByte();
                            l22Var.u(37);
                            char[] cArr = zza;
                            l22Var.u(cArr[(b & 255) >> 4]);
                            l22Var.u(cArr[b & 15]);
                        }
                        iCodePointAt2 = i;
                    } else {
                        if (!z2) {
                            if (iCodePointAt2 != 47) {
                                if (iCodePointAt2 == 37) {
                                    i = 37;
                                }
                            }
                            if (l22Var2 == null) {
                            }
                            l22Var2.R0(iCodePointAt2);
                            while (!l22Var2.c0()) {
                            }
                            iCodePointAt2 = i;
                        }
                        l22Var.R0(iCodePointAt2);
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                strD = l22Var.D();
                String str3 = this.zze;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                strReplace = str3.replace(sb.toString(), strD);
                if (zzb.matcher(strReplace).matches()) {
                    throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(str2));
                }
                this.zze = strReplace;
                return;
            }
            if (z || !(iCodePointAt == 47 || iCodePointAt == 37)) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                z2 = false;
                l22 l22Var3 = new l22();
                l22Var3.k(str2, 0, iCharCount);
                l22 l22Var22 = null;
                while (iCharCount < length) {
                }
                strD = l22Var3.D();
                String str32 = this.zze;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2);
                sb2.append("{");
                sb2.append(str);
                sb2.append("}");
                strReplace = str32.replace(sb2.toString(), strD);
                if (zzb.matcher(strReplace).matches()) {
                }
            }
        }
        strD = str2;
        String str322 = this.zze;
        StringBuilder sb22 = new StringBuilder(String.valueOf(str).length() + 2);
        sb22.append("{");
        sb22.append(str);
        sb22.append("}");
        strReplace = str322.replace(sb22.toString(), strD);
        if (zzb.matcher(strReplace).matches()) {
        }
    }

    public final void zze(String str, String str2, boolean z) {
        String str3 = this.zze;
        if (str3 != null) {
            HttpUrl httpUrl = this.zzd;
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder(str3);
            this.zzf = builderNewBuilder;
            if (builderNewBuilder == null) {
                String strValueOf = String.valueOf(httpUrl);
                String str4 = this.zze;
                StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + String.valueOf(str4).length());
                sb.append("Malformed URL. Base: ");
                sb.append(strValueOf);
                sb.append(", Relative: ");
                sb.append(str4);
                throw new IllegalArgumentException(sb.toString());
            }
            this.zze = null;
        }
        if (z) {
            this.zzf.addEncodedQueryParameter(str, str2);
        } else {
            this.zzf.addQueryParameter(str, str2);
        }
    }

    public final void zzf(String str, String str2, boolean z) {
        FormBody.Builder builder = this.zzl;
        if (z) {
            builder.addEncoded(str, str2);
        } else {
            builder.add(str, str2);
        }
    }

    public final void zzg(Headers headers, RequestBody requestBody) {
        this.zzk.addPart(headers, requestBody);
    }

    public final void zzh(MultipartBody.Part part) {
        this.zzk.addPart(part);
    }

    public final void zzi(RequestBody requestBody) {
        this.zzm = requestBody;
    }

    public final void zzj(Class cls, Object obj) {
        this.zzg.tag(cls, obj);
    }

    public final Request.Builder zzk() {
        HttpUrl httpUrlBuild;
        HttpUrl.Builder builder = this.zzf;
        if (builder != null) {
            httpUrlBuild = builder.build();
        } else {
            HttpUrl httpUrl = this.zzd;
            HttpUrl httpUrlResolve = httpUrl.resolve(this.zze);
            if (httpUrlResolve == null) {
                String strValueOf = String.valueOf(httpUrl);
                String str = this.zze;
                StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + String.valueOf(str).length());
                sb.append("Malformed URL. Base: ");
                sb.append(strValueOf);
                sb.append(", Relative: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString());
            }
            httpUrlBuild = httpUrlResolve;
        }
        RequestBody zzjzyVar = this.zzm;
        if (zzjzyVar == null) {
            FormBody.Builder builder2 = this.zzl;
            if (builder2 != null) {
                zzjzyVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.zzk;
                if (builder3 != null) {
                    zzjzyVar = builder3.build();
                } else if (this.zzj) {
                    zzjzyVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.zzi;
        if (mediaType != null) {
            if (zzjzyVar != null) {
                zzjzyVar = new zzjzy(zzjzyVar, mediaType);
            } else {
                this.zzh.add(FileSyncModel.ContentTypeHeader, mediaType.getMediaType());
            }
        }
        return this.zzg.url(httpUrlBuild).headers(this.zzh.build()).method(this.zzc, zzjzyVar);
    }
}
