package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/gom;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "outputDirPath", "templateRootDirPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditSessionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditSessionHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/session/TemplateBgTintBakerPath\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
/* loaded from: classes2.dex */
public final class gom {

    @NotNull
    public static final gom a = new gom();

    @Nullable
    public final String a(@NotNull TemplateImageItem template, @Nullable String outputDirPath, @Nullable String templateRootDirPath) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(template, "template");
        String bgShadeMask = template.getBgShadeMask();
        if (bgShadeMask == null || StringsKt.isBlank(bgShadeMask)) {
            String bgPath = template.getBgPath();
            if (bgPath == null || StringsKt.contains$default((CharSequence) bgPath, (CharSequence) "template_fg", false, 2, (Object) null)) {
                return null;
            }
            return bgPath;
        }
        String bgPath2 = template.getBgPath();
        if (bgPath2 != null) {
            if (StringsKt.isBlank(bgPath2) || StringsKt.contains$default((CharSequence) bgPath2, (CharSequence) "template_fg", false, 2, (Object) null)) {
                bgPath2 = null;
            }
            if (bgPath2 != null) {
                if (!new File(bgPath2).isFile()) {
                    bgPath2 = null;
                }
                if (bgPath2 != null) {
                    return bgPath2;
                }
            }
        }
        if (outputDirPath != null) {
            String str = !StringsKt.isBlank(outputDirPath) ? outputDirPath : null;
            if (str != null) {
                if (template.getBgShadeNotTint()) {
                    iIntValue = fom.a.i(template);
                } else {
                    Integer numC = otm.a.c(template.getBgColor());
                    if (numC == null) {
                        return null;
                    }
                    iIntValue = numC.intValue();
                }
                return fom.d(fom.a, template, iIntValue, str, null, templateRootDirPath, null, null, 104, null);
            }
        }
        return template.getBgPath();
    }
}
