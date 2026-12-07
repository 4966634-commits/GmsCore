package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.pool.WidgetLocaleColumn;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/dra;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/cra;", "entry", "Lcom/heytap/facekit/converter/context/pool/WidgetLocaleColumn;", "b", "(Lcom/oplus/aiunit/vision/cra;)Lcom/heytap/facekit/converter/context/pool/WidgetLocaleColumn;", "", "entries", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/Map;", ResourcesUtil.ResourceType.RAW, "c", "(Ljava/lang/String;)Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class dra {

    @NotNull
    public static final dra a = new dra();

    @NotNull
    public final Map<String, WidgetLocaleColumn> a(@NotNull List<LanguageWatchFaceNameEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (LanguageWatchFaceNameEntry languageWatchFaceNameEntry : entries) {
            WidgetLocaleColumn widgetLocaleColumnB = b(languageWatchFaceNameEntry);
            if (widgetLocaleColumnB != null) {
                if (linkedHashMap.containsKey(languageWatchFaceNameEntry.d())) {
                    td7.h(td7.a, "LanguageWatchFaceNameLocaleBridge", "buildPackKeyBridge", "duplicate packKey=" + languageWatchFaceNameEntry.d() + " at Language[" + languageWatchFaceNameEntry.getIndex() + "]; keep first", null, null, 24, null);
                } else {
                    linkedHashMap.put(languageWatchFaceNameEntry.d(), widgetLocaleColumnB);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r4.equals("zh_cn") != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4.equals("zh-tw") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r4.equals("zh-hk") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r4.equals("zh-cn") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r4.equals("en1") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r4.equals("tw") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (r4.equals("hk") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        if (r4.equals("en") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        if (r4.equals("cn") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
    
        if (r4.equals("str_en") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
    
        if (r4.equals("str_en1") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0093, code lost:
    
        return com.heytap.facekit.converter.context.pool.WidgetLocaleColumn.EN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009a, code lost:
    
        if (r4.equals("str_cn2") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        return com.heytap.facekit.converter.context.pool.WidgetLocaleColumn.ZH_TW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r4.equals("str_cn1") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
    
        return com.heytap.facekit.converter.context.pool.WidgetLocaleColumn.ZH_HK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b2, code lost:
    
        if (r4.equals("str_cn0") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r4.equals("zh_tw") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0114, code lost:
    
        return com.heytap.facekit.converter.context.pool.WidgetLocaleColumn.ZH_CN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r4.equals("zh_hk") == false) goto L58;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WidgetLocaleColumn b(@NotNull LanguageWatchFaceNameEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String strC = c(entry.getName());
        switch (strC.hashCode()) {
            case -1882067433:
                break;
            case -1882067432:
                break;
            case -1882067431:
                break;
            case -1882065510:
                break;
            case -891995785:
                break;
            case 3179:
                break;
            case 3241:
                break;
            case 3331:
                break;
            case 3715:
                break;
            case 100520:
                break;
            case 115814250:
                break;
            case 115814402:
                break;
            case 115814786:
                break;
            case 115862300:
                break;
            case 115862452:
                break;
            case 115862836:
                break;
            default:
                String item = entry.getItem();
                if (StringsKt.contains$default((CharSequence) item, (CharSequence) "香港", false, 2, (Object) null)) {
                    return WidgetLocaleColumn.ZH_HK;
                }
                if (StringsKt.contains$default((CharSequence) item, (CharSequence) "台湾", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) item, (CharSequence) "臺灣", false, 2, (Object) null)) {
                    return WidgetLocaleColumn.ZH_TW;
                }
                if (StringsKt.contains$default((CharSequence) item, (CharSequence) "英文", false, 2, (Object) null) || StringsKt.equals(item, "English", true)) {
                    return WidgetLocaleColumn.EN;
                }
                if (Intrinsics.areEqual(item, "中文") || !(!StringsKt.contains$default((CharSequence) item, (CharSequence) "中文", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) item, (CharSequence) "繁体", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) item, (CharSequence) "繁體", false, 2, (Object) null))) {
                    return WidgetLocaleColumn.ZH_CN;
                }
                return null;
        }
    }

    public final String c(String raw) {
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }
}
