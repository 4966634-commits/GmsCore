package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0007\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, d2 = {"", "otaVersion", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "sports", "b", "(Ljava/lang/String;Ljava/util/Collection;)Ljava/lang/String;", "value", "Lcom/oplus/aiunit/vision/pi7;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/pi7;", "snapshot", "currentOtaVersion", "", "e", "(Lcom/oplus/aiunit/vision/pi7;Ljava/lang/String;)Z", "deviceId", "c", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatmaxSportCapabilityStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatmaxSportCapabilityStore.kt\ncom/heytap/sports/recommend/service/FatmaxSportCapabilityStoreKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1869#2,2:107\n*S KotlinDebug\n*F\n+ 1 FatmaxSportCapabilityStore.kt\ncom/heytap/sports/recommend/service/FatmaxSportCapabilityStoreKt\n*L\n46#1:107,2\n*E\n"})
/* loaded from: classes7.dex */
public final class ri7 {
    @Nullable
    public static final FatmaxSportCapabilitySnapshot a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List listSplit$default = StringsKt.split$default((CharSequence) value, new char[]{'|'}, false, 3, 2, (Object) null);
        if (listSplit$default.size() == 3 && Intrinsics.areEqual(listSplit$default.get(0), "v2")) {
            try {
                byte[] bArrDecode = Base64.getUrlDecoder().decode((String) listSplit$default.get(1));
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                String str = new String(bArrDecode, UTF_8);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (((CharSequence) listSplit$default.get(2)).length() > 0) {
                    Iterator it = StringsKt.split$default((CharSequence) listSplit$default.get(2), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                        if (intOrNull == null) {
                            return null;
                        }
                        linkedHashSet.add(intOrNull);
                    }
                }
                return new FatmaxSportCapabilitySnapshot(d(str), linkedHashSet);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @NotNull
    public static final String b(@Nullable String str, @NotNull Collection<Integer> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        String strD = d(str);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = strD.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return "v2|" + encoderWithoutPadding.encodeToString(bytes) + "|" + CollectionsKt.joinToString$default(CollectionsKt.toSortedSet(sports), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final String c(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        String string = StringsKt.trim((CharSequence) deviceId).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @NotNull
    public static final String d(@Nullable String str) {
        if (str == null) {
            str = "";
        }
        return StringsKt.trim((CharSequence) str).toString();
    }

    public static final boolean e(@Nullable FatmaxSportCapabilitySnapshot fatmaxSportCapabilitySnapshot, @Nullable String str) {
        return !Intrinsics.areEqual(fatmaxSportCapabilitySnapshot != null ? fatmaxSportCapabilitySnapshot.getQueriedOtaVersion() : null, d(str));
    }
}
