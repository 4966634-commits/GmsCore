package okhttp3.internal.http;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.oplus.aiunit.vision.l22;
import com.platform.account.webview.constant.Constants;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u001f\"\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lokhttp3/Headers;", "", "headerName", "", "Lokhttp3/Challenge;", "parseChallenges", "(Lokhttp3/Headers;Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/l22;", "", "result", "", "readChallengeHeader", "(Lcom/oplus/aiunit/vision/l22;Ljava/util/List;)V", "", "skipCommasAndWhitespace", "(Lcom/oplus/aiunit/vision/l22;)Z", "", "prefix", "startsWith", "(Lcom/oplus/aiunit/vision/l22;B)Z", "readQuotedString", "(Lcom/oplus/aiunit/vision/l22;)Ljava/lang/String;", "readToken", "Lokhttp3/CookieJar;", "Lokhttp3/HttpUrl;", Constants.KEY_WEB_URL, "headers", "receiveHeaders", "(Lokhttp3/CookieJar;Lokhttp3/HttpUrl;Lokhttp3/Headers;)V", "Lokhttp3/Response;", "promisesBody", "(Lokhttp3/Response;)Z", "response", "hasBody", "Lokio/ByteString;", "QUOTED_STRING_DELIMITERS", "Lokio/ByteString;", "TOKEN_DELIMITERS", "okhttp"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "HttpHeaders")
/* loaded from: classes12.dex */
public final class HttpHeaders {
    private static final ByteString QUOTED_STRING_DELIMITERS;
    private static final ByteString TOKEN_DELIMITERS;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        QUOTED_STRING_DELIMITERS = companion.d("\"\\");
        TOKEN_DELIMITERS = companion.d("\t ,=");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "No longer supported", replaceWith = @ReplaceWith(expression = "response.promisesBody()", imports = {}))
    public static final boolean hasBody(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return promisesBody(response);
    }

    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull Headers parseChallenges, @NotNull String headerName) {
        Intrinsics.checkNotNullParameter(parseChallenges, "$this$parseChallenges");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = parseChallenges.size();
        for (int i = 0; i < size; i++) {
            if (StringsKt.equals(headerName, parseChallenges.name(i), true)) {
                try {
                    readChallengeHeader(new l22().P(parseChallenges.value(i)), arrayList);
                } catch (EOFException e) {
                    Platform.INSTANCE.get().log("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull Response promisesBody) {
        Intrinsics.checkNotNullParameter(promisesBody, "$this$promisesBody");
        if (Intrinsics.areEqual(promisesBody.request().method(), "HEAD")) {
            return false;
        }
        int iCode = promisesBody.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Util.headersContentLength(promisesBody) == -1 && !StringsKt.equals("chunked", Response.header$default(promisesBody, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void readChallengeHeader(l22 l22Var, List<Challenge> list) throws EOFException {
        String token;
        int iSkipAll;
        LinkedHashMap linkedHashMap;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipCommasAndWhitespace(l22Var);
                    token2 = readToken(l22Var);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipCommasAndWhitespace = skipCommasAndWhitespace(l22Var);
                token = readToken(l22Var);
                if (token == null) {
                    if (l22Var.c0()) {
                        list.add(new Challenge(token2, (Map<String, String>) MapsKt.emptyMap()));
                        return;
                    }
                    return;
                }
                byte b = (byte) 61;
                iSkipAll = Util.skipAll(l22Var, b);
                boolean zSkipCommasAndWhitespace2 = skipCommasAndWhitespace(l22Var);
                if (zSkipCommasAndWhitespace || (!zSkipCommasAndWhitespace2 && !l22Var.c0())) {
                    linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + Util.skipAll(l22Var, b);
                    while (true) {
                        if (token == null) {
                            token = readToken(l22Var);
                            if (skipCommasAndWhitespace(l22Var)) {
                                break;
                            }
                            iSkipAll2 = Util.skipAll(l22Var, b);
                            if (iSkipAll2 != 0) {
                                break;
                            }
                            if (iSkipAll2 > 1 || skipCommasAndWhitespace(l22Var)) {
                                return;
                            }
                            String quotedString = startsWith(l22Var, (byte) 34) ? readQuotedString(l22Var) : readToken(l22Var);
                            if (quotedString == null || ((String) linkedHashMap.put(token, quotedString)) != null) {
                                return;
                            }
                            if (!skipCommasAndWhitespace(l22Var) && !l22Var.c0()) {
                                return;
                            } else {
                                token = null;
                            }
                        } else if (iSkipAll2 != 0) {
                        }
                    }
                }
                list.add(new Challenge(token2, linkedHashMap));
                token2 = token;
            }
            Map mapSingletonMap = Collections.singletonMap(null, token + StringsKt.repeat(zzfjs.zzaO, iSkipAll));
            Intrinsics.checkNotNullExpressionValue(mapSingletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
            list.add(new Challenge(token2, (Map<String, String>) mapSingletonMap));
        }
    }

    private static final String readQuotedString(l22 l22Var) throws EOFException {
        byte b = (byte) 34;
        if (!(l22Var.readByte() == b)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        l22 l22Var2 = new l22();
        while (true) {
            long jI = l22Var.i(QUOTED_STRING_DELIMITERS);
            if (jI == -1) {
                return null;
            }
            if (l22Var.o0(jI) == b) {
                l22Var2.write(l22Var, jI);
                l22Var.readByte();
                return l22Var2.D();
            }
            if (l22Var.getSize() == jI + 1) {
                return null;
            }
            l22Var2.write(l22Var, jI);
            l22Var.readByte();
            l22Var2.write(l22Var, 1L);
        }
    }

    private static final String readToken(l22 l22Var) {
        long jI = l22Var.i(TOKEN_DELIMITERS);
        if (jI == -1) {
            jI = l22Var.getSize();
        }
        if (jI != 0) {
            return l22Var.q(jI);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull CookieJar receiveHeaders, @NotNull HttpUrl url, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(receiveHeaders, "$this$receiveHeaders");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (receiveHeaders == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.INSTANCE.parseAll(url, headers);
        if (all.isEmpty()) {
            return;
        }
        receiveHeaders.saveFromResponse(url, all);
    }

    private static final boolean skipCommasAndWhitespace(l22 l22Var) throws EOFException {
        boolean z = false;
        while (!l22Var.c0()) {
            byte bO0 = l22Var.o0(0L);
            if (bO0 == 9 || bO0 == 32) {
                l22Var.readByte();
            } else {
                if (bO0 != 44) {
                    break;
                }
                l22Var.readByte();
                z = true;
            }
        }
        return z;
    }

    private static final boolean startsWith(l22 l22Var, byte b) {
        return !l22Var.c0() && l22Var.o0(0L) == b;
    }
}
