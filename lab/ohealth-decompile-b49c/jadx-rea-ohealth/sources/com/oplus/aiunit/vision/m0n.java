package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u0012*\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u0012*\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u0012*\u00060\u000ej\u0002`\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/m0n;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "packageName", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "f", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "c", "(Ljava/lang/StringBuilder;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Lcom/oplus/aiunit/vision/f2n;", "slot", "d", "(Ljava/lang/StringBuilder;Lcom/oplus/aiunit/vision/f2n;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "e", "(Ljava/lang/StringBuilder;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "path", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareFingerprint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareFingerprint.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareFingerprint\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1869#2,2:198\n1869#2,2:200\n1869#2,2:202\n1869#2,2:210\n1869#2,2:212\n216#3,2:204\n216#3:206\n216#3,2:207\n217#3:209\n1#4:214\n*S KotlinDebug\n*F\n+ 1 TemplateShareFingerprint.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareFingerprint\n*L\n44#1:198,2\n45#1:200,2\n46#1:202,2\n67#1:210,2\n75#1:212,2\n53#1:204,2\n58#1:206\n60#1:207,2\n58#1:209\n*E\n"})
/* loaded from: classes2.dex */
public final class m0n {

    @NotNull
    public static final m0n a = new m0n();

    public static final CharSequence g(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final CharSequence i(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void c(StringBuilder sb, TemplateImageItem templateImageItem) {
        sb.append("img|");
        String widgetId = templateImageItem.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        sb.append(widgetId);
        sb.append('|');
        String relatedId = templateImageItem.getRelatedId();
        if (relatedId == null) {
            relatedId = "";
        }
        sb.append(relatedId);
        sb.append('|');
        String dataSourceId = templateImageItem.getDataSourceId();
        if (dataSourceId == null) {
            dataSourceId = "";
        }
        sb.append(dataSourceId);
        sb.append('|');
        sb.append(j(templateImageItem));
        sb.append('|');
        sb.append(h(templateImageItem.getPresetImagePath()));
        sb.append('|');
        sb.append(h(templateImageItem.getBgPath()));
        sb.append('|');
        sb.append(h(templateImageItem.getFgPath()));
        sb.append('|');
        sb.append(templateImageItem.getUserImageReplaced());
        sb.append('|');
        sb.append(templateImageItem.getPositionX());
        sb.append('|');
        sb.append(templateImageItem.getPositionY());
        sb.append('|');
        sb.append(templateImageItem.getWidthPx());
        sb.append('|');
        sb.append(templateImageItem.getHeightPx());
        sb.append('|');
        sb.append(templateImageItem.getContentScale());
        sb.append('|');
        sb.append(templateImageItem.getContentTranslateX());
        sb.append('|');
        sb.append(templateImageItem.getContentTranslateY());
        sb.append('|');
        sb.append(templateImageItem.getTextureWindowVisibleW());
        sb.append('|');
        sb.append(templateImageItem.getTextureWindowVisibleH());
        sb.append('|');
        sb.append(templateImageItem.getTextureWindowPanX());
        sb.append('|');
        sb.append(templateImageItem.getTextureWindowPanY());
        sb.append('|');
        String bgColor = templateImageItem.getBgColor();
        if (bgColor == null) {
            bgColor = "";
        }
        sb.append(bgColor);
        sb.append('|');
        sb.append(templateImageItem.getMatched());
        sb.append('|');
        sb.append(templateImageItem.getDofEnabled());
        sb.append('|');
        sb.append(templateImageItem.getCutoutEnabled());
        sb.append('|');
        sb.append(templateImageItem.getPenetrationEnabled());
        sb.append('|');
        sb.append(templateImageItem.getBehindTime());
        sb.append('|');
        sb.append(templateImageItem.getLocked());
        sb.append('|');
        sb.append(templateImageItem.getMediaType().name());
        sb.append('|');
        sb.append(templateImageItem.getContentType().name());
        sb.append('|');
        sb.append(templateImageItem.getMotionEnabled());
        sb.append('|');
        String videoContentKey = templateImageItem.getVideoContentKey();
        if (videoContentKey == null) {
            videoContentKey = "";
        }
        sb.append(videoContentKey);
        sb.append('|');
        sb.append(h(templateImageItem.getBorderPath()));
        sb.append('|');
        String videoFusionModeName = templateImageItem.getVideoFusionModeName();
        sb.append(videoFusionModeName != null ? videoFusionModeName : "");
        sb.append('|');
        TemplateStrokeParams strokeParams = templateImageItem.getStrokeParams();
        sb.append(strokeParams.getEnabled());
        sb.append('|');
        sb.append(strokeParams.getColor());
        sb.append('|');
        sb.append(strokeParams.getStrokeWidth());
        sb.append('|');
        sb.append(strokeParams.getStrokeOffset());
        sb.append('|');
        sb.append(strokeParams.getStyle());
        sb.append('|');
        sb.append(strokeParams.getCapStyle());
        sb.append('|');
    }

    public final void d(StringBuilder sb, TemplateTextState templateTextState) {
        sb.append("text|");
        sb.append(templateTextState.getSlotId());
        sb.append('|');
        String text = templateTextState.getText();
        if (text == null) {
            text = "";
        }
        sb.append(text);
        sb.append('|');
        String colorHex = templateTextState.getColorHex();
        if (colorHex == null) {
            colorHex = "";
        }
        sb.append(colorHex);
        sb.append('|');
        String fontId = templateTextState.getFontId();
        sb.append(fontId != null ? fontId : "");
        sb.append('|');
        sb.append(templateTextState.getFontWeight());
        sb.append('|');
        sb.append(templateTextState.getTextSize());
        sb.append('|');
        sb.append(templateTextState.getMaxFontSize());
        sb.append('|');
        sb.append(templateTextState.getMinFontSize());
        sb.append('|');
        sb.append(templateTextState.getMaxWidth());
        sb.append('|');
        sb.append(templateTextState.getAlign());
        sb.append('|');
        sb.append(templateTextState.u());
        sb.append('|');
        sb.append(templateTextState.v());
        sb.append('|');
        sb.append(templateTextState.getRectW());
        sb.append('|');
        sb.append(templateTextState.getRectH());
        sb.append('|');
        sb.append(h(templateTextState.getDrawableLeftPath()));
        sb.append('|');
        sb.append(h(templateTextState.getDrawableRightPath()));
        sb.append('|');
        sb.append(templateTextState.getDrawableSpacing());
    }

    public final void e(StringBuilder sb, TemplateTimeState templateTimeState) {
        sb.append("time|");
        String timeStyleId = templateTimeState.getTimeStyleId();
        if (timeStyleId == null) {
            timeStyleId = "";
        }
        sb.append(timeStyleId);
        sb.append('|');
        String fontId = templateTimeState.getFontId();
        if (fontId == null) {
            fontId = "";
        }
        sb.append(fontId);
        sb.append('|');
        String fontWeightId = templateTimeState.getFontWeightId();
        if (fontWeightId == null) {
            fontWeightId = "";
        }
        sb.append(fontWeightId);
        sb.append('|');
        String colorHex = templateTimeState.getColorHex();
        if (colorHex == null) {
            colorHex = "";
        }
        sb.append(colorHex);
        sb.append('|');
        sb.append(templateTimeState.getColorShade());
        sb.append('|');
        String finalColorHex = templateTimeState.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = "";
        }
        sb.append(finalColorHex);
        sb.append('|');
        sb.append(templateTimeState.getStartX());
        sb.append('|');
        sb.append(templateTimeState.getStartY());
        sb.append('|');
        sb.append(templateTimeState.getWidth());
        sb.append('|');
        sb.append(templateTimeState.getHeight());
        sb.append('|');
        String styleType = templateTimeState.getStyleType();
        sb.append(styleType != null ? styleType : "");
        sb.append('|');
        sb.append(templateTimeState.getTimeBgStartX());
        sb.append('|');
        sb.append(templateTimeState.getTimeBgStartY());
        sb.append('|');
        sb.append(templateTimeState.getTimeBgWidth());
        sb.append('|');
        sb.append(templateTimeState.getTimeBgHeight());
    }

    @NotNull
    public final String f(@NotNull qnm template, @NotNull TemplateUiState state, @NotNull String packageName, @Nullable Proto.DeviceInfo deviceInfo) throws NoSuchAlgorithmException {
        List<StickerSnapshot> listB;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        StringBuilder sb = new StringBuilder();
        sb.append("template|");
        sb.append(template.j());
        sb.append('|');
        sb.append(template.m());
        sb.append('|');
        sb.append(packageName);
        sb.append('|');
        String model = deviceInfo != null ? deviceInfo.getModel() : null;
        if (model == null) {
            model = "";
        }
        sb.append(model);
        sb.append('|');
        String deviceMac = deviceInfo != null ? deviceInfo.getDeviceMac() : null;
        if (deviceMac == null) {
            deviceMac = "";
        }
        sb.append(deviceMac);
        sb.append('|');
        String dataSourceCategoryId = state.getDataSourceCategoryId();
        if (dataSourceCategoryId == null) {
            dataSourceCategoryId = "";
        }
        sb.append(dataSourceCategoryId);
        sb.append('|');
        Iterator<T> it = state.getImage().b().iterator();
        while (it.hasNext()) {
            a.c(sb, (TemplateImageItem) it.next());
        }
        Iterator<T> it2 = state.o().iterator();
        while (it2.hasNext()) {
            a.d(sb, (TemplateTextState) it2.next());
        }
        for (TemplateTimeRenderItem templateTimeRenderItem : state.getTimeRender().d()) {
            sb.append("timeItem|");
            String imageKey = templateTimeRenderItem.getImageKey();
            if (imageKey == null) {
                imageKey = "";
            }
            sb.append(imageKey);
            sb.append('|');
            String matchedTimeStyleId = templateTimeRenderItem.getMatchedTimeStyleId();
            if (matchedTimeStyleId == null) {
                matchedTimeStyleId = "";
            }
            sb.append(matchedTimeStyleId);
            sb.append('|');
            a.e(sb, templateTimeRenderItem.getTimeState());
        }
        a.e(sb, state.getTimeRender().f());
        for (Map.Entry entry : MapsKt.toSortedMap(state.t()).entrySet()) {
            String str = (String) entry.getKey();
            TemplateScopedTimeColor templateScopedTimeColor = (TemplateScopedTimeColor) entry.getValue();
            sb.append("timeColor|");
            sb.append(str);
            sb.append('|');
            String colorHex = templateScopedTimeColor.getColorHex();
            if (colorHex == null) {
                colorHex = "";
            }
            sb.append(colorHex);
            sb.append('|');
            String finalColorHex = templateScopedTimeColor.getFinalColorHex();
            if (finalColorHex == null) {
                finalColorHex = "";
            }
            sb.append(finalColorHex);
            sb.append('|');
        }
        for (Map.Entry entry2 : MapsKt.toSortedMap(state.p()).entrySet()) {
            String str2 = (String) entry2.getKey();
            Map map = (Map) entry2.getValue();
            sb.append("textColor|");
            sb.append(str2);
            Intrinsics.checkNotNull(map);
            for (Map.Entry entry3 : MapsKt.toSortedMap(map).entrySet()) {
                String str3 = (String) entry3.getKey();
                String str4 = (String) entry3.getValue();
                sb.append('|');
                sb.append(str3);
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(str4);
            }
            sb.append('|');
        }
        sb.append("frame|");
        TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        if (id == null) {
            id = "";
        }
        sb.append(id);
        sb.append('|');
        for (TemplateWidgetSlotState templateWidgetSlotState : state.getWidget().b()) {
            sb.append("widget|");
            sb.append(templateWidgetSlotState.getSlotId());
            sb.append('|');
            sb.append(templateWidgetSlotState.getWidgetId());
            sb.append('|');
            sb.append(templateWidgetSlotState.getProviderId());
            sb.append('|');
            sb.append(templateWidgetSlotState.getEnabled());
            sb.append('|');
            String font = templateWidgetSlotState.getFont();
            if (font == null) {
                font = "";
            }
            sb.append(font);
            sb.append('|');
            String color = templateWidgetSlotState.getColor();
            if (color == null) {
                color = "";
            }
            sb.append(color);
            sb.append('|');
            String align = templateWidgetSlotState.getAlign();
            if (align == null) {
                align = "";
            }
            sb.append(align);
            sb.append('|');
            Integer textSize = templateWidgetSlotState.getTextSize();
            sb.append(textSize != null ? textSize.intValue() : -1);
            sb.append('|');
            sb.append(templateWidgetSlotState.getPositionX());
            sb.append('|');
            sb.append(templateWidgetSlotState.getPositionY());
            sb.append('|');
            sb.append(templateWidgetSlotState.getWidth());
            sb.append('|');
            sb.append(templateWidgetSlotState.getHeight());
            sb.append('|');
        }
        TemplateStickerLayer sticker = state.getSticker();
        if (sticker != null && (listB = sticker.b()) != null) {
            for (StickerSnapshot stickerSnapshot : listB) {
                sb.append("sticker|");
                sb.append(stickerSnapshot.getId());
                sb.append('|');
                sb.append(a.h(stickerSnapshot.getPath()));
                sb.append('|');
                sb.append(stickerSnapshot.getScale());
                sb.append('|');
                sb.append(stickerSnapshot.getRotation());
                sb.append('|');
                sb.append(stickerSnapshot.getCenterX());
                sb.append('|');
                sb.append(stickerSnapshot.getCenterY());
                sb.append('|');
            }
        }
        TemplateMultiCompositeState multiComposite = state.getMultiComposite();
        sb.append("multi|");
        m0n m0nVar = a;
        sb.append(m0nVar.h(multiComposite.getRawBgPath()));
        sb.append('|');
        sb.append(m0nVar.h(multiComposite.getBakedBgPath()));
        sb.append('|');
        sb.append(m0nVar.h(multiComposite.getFgPath()));
        sb.append('|');
        sb.append(multiComposite.getSourceRevision());
        sb.append('|');
        String timeBgSignature = multiComposite.getTimeBgSignature();
        sb.append(timeBgSignature != null ? timeBgSignature : "");
        String string = sb.toString();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.k0n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m0n.g(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h(String path) {
        String strM4889constructorimpl;
        String strJoinToString$default;
        if (path == null) {
            return "";
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return "";
        }
        if ((!StringsKt.contains$default((CharSequence) path, '/', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) path, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) || StringsKt.startsWith$default(path, "content://", false, 2, (Object) null)) {
            return path;
        }
        String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "file://");
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(strRemovePrefix);
            if (file.isFile()) {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i < 0) {
                            break;
                        }
                        if (i > 0) {
                            messageDigest.update(bArr, 0, i);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.l0n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return m0n.i(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                } finally {
                }
            } else {
                strJoinToString$default = path;
            }
            strM4889constructorimpl = Result.m4889constructorimpl(strJoinToString$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m4895isFailureimpl(strM4889constructorimpl)) {
            path = strM4889constructorimpl;
        }
        return path;
    }

    public final String j(TemplateImageItem item) {
        if (!item.getMediaType().isVideoLike()) {
            return h(item.getSourceUri());
        }
        String videoContentKey = item.getVideoContentKey();
        if (videoContentKey != null) {
            if (StringsKt.isBlank(videoContentKey)) {
                videoContentKey = null;
            }
            if (videoContentKey != null) {
                return videoContentKey;
            }
        }
        return h(item.getSourceUri());
    }
}
