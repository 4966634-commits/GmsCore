package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.AspectDeviceLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 22\u00020\u0001:\u0001 B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u000b\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/x4a;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "imageIndex", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)V", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "previewView", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/coui/appcompat/imageview/COUIRoundImageView;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Z", "", "d", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "j", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "k", "I", "b", "setImageIndex", "(I)V", CmcdData.STREAM_TYPE_LIVE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImgSelectItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgSelectItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgSelectItem\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,129:1\n200#2:130\n200#2:131\n200#2:145\n200#2:146\n200#2:147\n200#2:148\n1#3:132\n310#4:133\n326#4,4:134\n311#4:138\n310#4:139\n326#4,4:140\n311#4:144\n*S KotlinDebug\n*F\n+ 1 ImgSelectItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgSelectItem\n*L\n36#1:130\n38#1:131\n97#1:145\n98#1:146\n113#1:147\n114#1:148\n65#1:133\n65#1:134,4\n65#1:138\n83#1:139\n83#1:140,4\n83#1:144\n*E\n"})
/* loaded from: classes2.dex */
public final class x4a extends JViewBean {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final TemplateImageItem template;

    /* renamed from: k, reason: from kotlin metadata */
    public int imageIndex;

    public x4a() {
        this(null, null, 0, 7, null);
    }

    public final boolean a(COUIRoundImageView previewView, Proto.DeviceInfo deviceInfo) {
        int iA = oth.a(previewView.getContext(), 100.0f);
        if (deviceInfo == null) {
            ViewGroup.LayoutParams layoutParams = previewView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = iA;
            layoutParams.height = iA;
            previewView.setLayoutParams(layoutParams);
            previewView.setType(1);
            previewView.setBorderRectRadius(oth.a(previewView.getContext(), 20.0f));
            return false;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(deviceInfo.getScreenWidth(), 1.0f);
        float f = iA;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt((RangesKt.coerceAtLeast(deviceInfo.getScreenHeight(), 1.0f) / fCoerceAtLeast) * f), 1);
        float f2 = f / fCoerceAtLeast;
        boolean z = deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL;
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt(deviceInfo.getScreenRadius() * f2), 0);
        ViewGroup.LayoutParams layoutParams2 = previewView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams2.width = iA;
        layoutParams2.height = iCoerceAtLeast;
        previewView.setLayoutParams(layoutParams2);
        if (z) {
            previewView.setType(0);
            return z;
        }
        previewView.setType(1);
        previewView.setBorderRectRadius(iCoerceAtLeast2);
        return z;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (oldData == null) {
            return false;
        }
        if (!(oldData instanceof x4a)) {
            oldData = null;
        }
        x4a x4aVar = (x4a) oldData;
        if (x4aVar == null || newData == null) {
            return false;
        }
        if (!(newData instanceof x4a)) {
            newData = null;
        }
        x4a x4aVar2 = (x4a) newData;
        if (x4aVar2 == null) {
            return false;
        }
        x4aVar.imageIndex = x4aVar2.imageIndex;
        TemplateImageItem templateImageItem = x4aVar.template;
        TemplateImageItem templateImageItem2 = x4aVar2.template;
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getSourceUri() : null, templateImageItem2 != null ? templateImageItem2.getSourceUri() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Long.valueOf(templateImageItem.getEditVersion()) : null, templateImageItem2 != null ? Long.valueOf(templateImageItem2.getEditVersion()) : null)) {
            return false;
        }
        if ((templateImageItem != null ? templateImageItem.getMediaType() : null) != (templateImageItem2 != null ? templateImageItem2.getMediaType() : null)) {
            return false;
        }
        if (Intrinsics.areEqual(templateImageItem != null ? Boolean.valueOf(templateImageItem.getMotionEnabled()) : null, templateImageItem2 != null ? Boolean.valueOf(templateImageItem2.getMotionEnabled()) : null)) {
            return Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getOrigin() : null, templateImageItem2 != null ? templateImageItem2.getOrigin() : null);
        }
        return false;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (oldData == newData) {
            return true;
        }
        if (oldData == null) {
            return false;
        }
        if (!(oldData instanceof x4a)) {
            oldData = null;
        }
        x4a x4aVar = (x4a) oldData;
        if (x4aVar == null || newData == null) {
            return false;
        }
        if (!(newData instanceof x4a)) {
            newData = null;
        }
        x4a x4aVar2 = (x4a) newData;
        if (x4aVar2 == null) {
            return false;
        }
        return Intrinsics.areEqual(x4aVar.d(), x4aVar2.d());
    }

    /* renamed from: b, reason: from getter */
    public final int getImageIndex() {
        return this.imageIndex;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_tab_img_select_item;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final TemplateImageItem getTemplate() {
        return this.template;
    }

    public final String d() {
        TemplateImageItem templateImageItem = this.template;
        if (templateImageItem == null) {
            return "add";
        }
        String widgetId = templateImageItem.getWidgetId();
        String str = null;
        if (widgetId != null) {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId != null) {
                return widgetId;
            }
        }
        String sourceUri = templateImageItem.getSourceUri();
        if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
            str = sourceUri;
        }
        return str == null ? String.valueOf(this.imageIndex) : str;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_style);
        Intrinsics.checkNotNull(cOUIRoundImageView);
        boolean zA = a(cOUIRoundImageView, this.deviceInfo);
        if (zA) {
            ViewParent parent = cOUIRoundImageView.getParent();
            if (!(parent instanceof AspectDeviceLayout)) {
                parent = null;
            }
            AspectDeviceLayout aspectDeviceLayout = (AspectDeviceLayout) parent;
            if (aspectDeviceLayout != null) {
                aspectDeviceLayout.setRatio(1.0f);
            }
        }
        ViewParent parent2 = cOUIRoundImageView.getParent();
        if (!(parent2 instanceof AspectDeviceLayout)) {
            parent2 = null;
        }
        AspectDeviceLayout aspectDeviceLayout2 = (AspectDeviceLayout) parent2;
        if (aspectDeviceLayout2 != null) {
            aspectDeviceLayout2.h(this.template);
        }
        TemplateImageItem templateImageItem = this.template;
        if (templateImageItem == null) {
            cOUIRoundImageView.setImageResource(zA ? com.heytap.health.watch.watchface.R$drawable.watch_face_flexible_add_photo : com.heytap.health.watch.watchface.R$drawable.watch_face_template_s_add_photo);
            return;
        }
        Bitmap origin = templateImageItem.getOrigin();
        if (origin != null) {
            Bitmap bitmap = origin.isRecycled() ? null : origin;
            if (bitmap != null) {
                cOUIRoundImageView.setImageBitmap(bitmap);
                return;
            }
        }
        TemplateImageItem templateImageItem2 = this.template;
        if (templateImageItem2 != null) {
            com.bumptech.glide.a.t(cOUIRoundImageView.getContext()).x(stm.a.n(templateImageItem2)).o0(true).f(ta6.b).I0(cOUIRoundImageView);
        }
    }

    public /* synthetic */ x4a(Proto.DeviceInfo deviceInfo, TemplateImageItem templateImageItem, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : deviceInfo, (i2 & 2) != 0 ? null : templateImageItem, (i2 & 4) != 0 ? -1 : i);
    }

    public x4a(@Nullable Proto.DeviceInfo deviceInfo, @Nullable TemplateImageItem templateImageItem, int i) {
        this.deviceInfo = deviceInfo;
        this.template = templateImageItem;
        this.imageIndex = i;
    }
}
