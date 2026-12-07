package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.ImageTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.StickerTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.TextTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment;
import com.heytap.health.watchface.business.creation.category.template.fragment.WidgetTabFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/c2n;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/b2n;", DBTableConstants.BreathRateTable.CONFIG, "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/b2n;)Landroidx/fragment/app/Fragment;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class c2n {

    @NotNull
    public static final c2n a = new c2n();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateElementType.values().length];
            try {
                iArr[TemplateElementType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateElementType.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateElementType.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TemplateElementType.FRAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TemplateElementType.STICKER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TemplateElementType.WIDGET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Fragment a(@NotNull TemplateTabConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        switch (a.$EnumSwitchMapping$0[config.getType().ordinal()]) {
            case 1:
                return ImageTabFragment.INSTANCE.a(config.getTitle(), config.getId(), config.getContentType());
            case 2:
                return TimeTabFragment.INSTANCE.a(config.getTitle(), config.getId());
            case 3:
                return TextTabFragment.INSTANCE.a(config.getTitle(), config.getId());
            case 4:
                return FrameTabFragment.INSTANCE.a(config.getTitle(), config.getId());
            case 5:
                return StickerTabFragment.INSTANCE.a(config.getTitle(), config.getId());
            case 6:
                return WidgetTabFragment.INSTANCE.a(config.getTitle(), config.getId());
            default:
                hnp.g("TemplateTabPageFactory", "Not support " + config.getType() + ",detail config:" + config);
                return TextTabFragment.INSTANCE.a(config.getTitle(), config.getId());
        }
    }
}
