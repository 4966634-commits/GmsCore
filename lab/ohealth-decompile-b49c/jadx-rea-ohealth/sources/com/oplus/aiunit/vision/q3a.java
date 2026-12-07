package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u0004\u0018\u00010\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/q3a;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "c", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;)Ljava/lang/String;", "", "e", "(Ljava/lang/Boolean;)Z", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;)Z", "Lcom/google/gson/JsonObject;", "slotObj", "coverRelative", "", "g", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "", "covers", "packRoot", "d", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "key", "relative", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/google/gson/JsonObject;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSlotPersistMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSlotPersistMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/install/ImageSlotPersistMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
/* loaded from: classes2.dex */
public final class q3a {

    @NotNull
    public static final q3a a = new q3a();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateSlotMediaType.values().length];
            try {
                iArr[TemplateSlotMediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateSlotMediaType.LIVEPHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateSlotMediaType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void a(@NotNull JsonObject slotObj, @NotNull String key, @Nullable String relative) {
        Intrinsics.checkNotNullParameter(slotObj, "slotObj");
        Intrinsics.checkNotNullParameter(key, "key");
        if (relative == null || StringsKt.isBlank(relative)) {
            slotObj.remove(key);
        } else {
            slotObj.addProperty(key, relative);
        }
    }

    @NotNull
    public final String b(@NotNull TemplateSlotMediaType mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        int i = a.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            return "VIDEO";
        }
        if (i == 2) {
            return "LIVEPHOTO";
        }
        if (i == 3) {
            return "IMAGE";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final TemplateSlotMediaType c(@Nullable String raw) {
        return StringsKt.equals(raw, "VIDEO", true) ? TemplateSlotMediaType.VIDEO : (StringsKt.equals(raw, "LIVEPHOTO", true) || StringsKt.equals(raw, "LIVE_PHOTO", true)) ? TemplateSlotMediaType.LIVEPHOTO : TemplateSlotMediaType.IMAGE;
    }

    @Nullable
    public final String d(@NotNull List<String> covers, @NotNull String packRoot) {
        Intrinsics.checkNotNullParameter(covers, "covers");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        String str = (String) CollectionsKt.firstOrNull((List) covers);
        if (str != null) {
            String str2 = !StringsKt.isBlank(str) ? str : null;
            if (str2 != null) {
                return new File(packRoot, StringsKt.replace$default(str2, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null)).getAbsolutePath();
            }
        }
        return null;
    }

    public final boolean e(@Nullable Boolean raw) {
        if (raw != null) {
            return raw.booleanValue();
        }
        return false;
    }

    public final boolean f(@NotNull TemplateSlotMediaType mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return mediaType == TemplateSlotMediaType.VIDEO || mediaType == TemplateSlotMediaType.LIVEPHOTO;
    }

    public final void g(@NotNull JsonObject slotObj, @Nullable String coverRelative) {
        Intrinsics.checkNotNullParameter(slotObj, "slotObj");
        slotObj.remove("cover");
        if (coverRelative == null || StringsKt.isBlank(coverRelative)) {
            slotObj.remove("covers");
            return;
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(coverRelative);
        Unit unit = Unit.INSTANCE;
        slotObj.add("covers", jsonArray);
    }

    public final void h(@NotNull JsonObject slotObj, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(slotObj, "slotObj");
        Intrinsics.checkNotNullParameter(item, "item");
        slotObj.addProperty("mediaType", b(item.getMediaType()));
        if (f(item.getMediaType())) {
            slotObj.addProperty("motionEnabled", Boolean.valueOf(item.getMotionEnabled()));
        } else {
            slotObj.remove("motionEnabled");
        }
    }
}
