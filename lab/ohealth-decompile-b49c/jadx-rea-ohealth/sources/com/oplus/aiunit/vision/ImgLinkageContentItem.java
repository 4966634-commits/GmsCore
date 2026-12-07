package com.oplus.aiunit.vision;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.ColorUtils;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0001+B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u000eJ\u001a\u0010%\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020\u00172\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00172\u0006\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020)H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010\"¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/u4a;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "imageIndex", "", DBHealthReviewPlan.TITLE, "subtitle", "themeColorArgb", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "slotMaskPath", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)V", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "card", "Landroid/widget/TextView;", "titleTv", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;Landroid/widget/TextView;)V", "titleView", "subtitleView", "c", "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "imageView", "b", "(Landroid/widget/ImageView;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "d", "j", "Ljava/lang/String;", "getTitle", "k", "getSubtitle", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Integer;", "getThemeColorArgb", "()Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "getTemplate", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "n", "getSlotMaskPath", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImgLinkageContentItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgLinkageContentItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgLinkageContentItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,184:1\n1#2:185\n200#3:186\n200#3:187\n200#3:188\n200#3:189\n*S KotlinDebug\n*F\n+ 1 ImgLinkageContentItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgLinkageContentItem\n*L\n155#1:186\n156#1:187\n180#1:188\n181#1:189\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.u4a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImgLinkageContentItem extends JViewBean {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int imageIndex;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer themeColorArgb;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateImageItem template;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final String slotMaskPath;

    public ImgLinkageContentItem(int i, @NotNull String title, @NotNull String subtitle, @Nullable Integer num, @Nullable TemplateImageItem templateImageItem, @Nullable String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.imageIndex = i;
        this.title = title;
        this.subtitle = subtitle;
        this.themeColorArgb = num;
        this.template = templateImageItem;
        this.slotMaskPath = str;
    }

    public final void a(View card, TextView titleTv) {
        float fA = oth.a(card.getContext(), 16.0f);
        Integer num = this.themeColorArgb;
        int alphaComponent = num != null ? ColorUtils.setAlphaComponent(num.intValue(), 41) : -14013910;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(fA);
        gradientDrawable.setColor(alphaComponent);
        card.setBackground(gradientDrawable);
        card.setClipToOutline(true);
        Integer num2 = this.themeColorArgb;
        if (num2 != null) {
            titleTv.setTextColor(num2.intValue());
        } else {
            titleTv.setTextColor(card.getContext().getColor(com.heytap.health.watch.watchface.R$color.watch_face_template_tab_text_unselected));
        }
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        MatchedColorInfo matchedColors;
        MatchedColorInfo matchedColors2;
        if (!(oldData instanceof ImgLinkageContentItem)) {
            oldData = null;
        }
        ImgLinkageContentItem imgLinkageContentItem = (ImgLinkageContentItem) oldData;
        if (imgLinkageContentItem == null) {
            return false;
        }
        if (!(newData instanceof ImgLinkageContentItem)) {
            newData = null;
        }
        ImgLinkageContentItem imgLinkageContentItem2 = (ImgLinkageContentItem) newData;
        if (imgLinkageContentItem2 == null) {
            return false;
        }
        TemplateImageItem templateImageItem = imgLinkageContentItem.template;
        TemplateImageItem templateImageItem2 = imgLinkageContentItem2.template;
        if (imgLinkageContentItem.imageIndex != imgLinkageContentItem2.imageIndex || !Intrinsics.areEqual(imgLinkageContentItem.title, imgLinkageContentItem2.title) || !Intrinsics.areEqual(imgLinkageContentItem.subtitle, imgLinkageContentItem2.subtitle) || !Intrinsics.areEqual(imgLinkageContentItem.themeColorArgb, imgLinkageContentItem2.themeColorArgb)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Long.valueOf(templateImageItem.getEditVersion()) : null, templateImageItem2 != null ? Long.valueOf(templateImageItem2.getEditVersion()) : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getFgPath() : null, templateImageItem2 != null ? templateImageItem2.getFgPath() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getBgPath() : null, templateImageItem2 != null ? templateImageItem2.getBgPath() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getCover() : null, templateImageItem2 != null ? templateImageItem2.getCover() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Boolean.valueOf(templateImageItem.getCutoutEnabled()) : null, templateImageItem2 != null ? Boolean.valueOf(templateImageItem2.getCutoutEnabled()) : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getBgColor() : null, templateImageItem2 != null ? templateImageItem2.getBgColor() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual((templateImageItem == null || (matchedColors2 = templateImageItem.getMatchedColors()) == null) ? null : matchedColors2.getPrimaryColor(), (templateImageItem2 == null || (matchedColors = templateImageItem2.getMatchedColors()) == null) ? null : matchedColors.getPrimaryColor())) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? templateImageItem.getStrokeParams() : null, templateImageItem2 != null ? templateImageItem2.getStrokeParams() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Float.valueOf(templateImageItem.getContentScale()) : null, templateImageItem2 != null ? Float.valueOf(templateImageItem2.getContentScale()) : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Float.valueOf(templateImageItem.getContentTranslateX()) : null, templateImageItem2 != null ? Float.valueOf(templateImageItem2.getContentTranslateX()) : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(templateImageItem != null ? Float.valueOf(templateImageItem.getContentTranslateY()) : null, templateImageItem2 != null ? Float.valueOf(templateImageItem2.getContentTranslateY()) : null)) {
            return false;
        }
        if (Intrinsics.areEqual(templateImageItem != null ? Integer.valueOf(templateImageItem.getContentViewWidth()) : null, templateImageItem2 != null ? Integer.valueOf(templateImageItem2.getContentViewWidth()) : null)) {
            return Intrinsics.areEqual(templateImageItem != null ? Integer.valueOf(templateImageItem.getContentViewHeight()) : null, templateImageItem2 != null ? Integer.valueOf(templateImageItem2.getContentViewHeight()) : null) && Intrinsics.areEqual(imgLinkageContentItem.slotMaskPath, imgLinkageContentItem2.slotMaskPath);
        }
        return false;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof ImgLinkageContentItem)) {
            oldData = null;
        }
        ImgLinkageContentItem imgLinkageContentItem = (ImgLinkageContentItem) oldData;
        if (imgLinkageContentItem == null) {
            return false;
        }
        if (!(newData instanceof ImgLinkageContentItem)) {
            newData = null;
        }
        ImgLinkageContentItem imgLinkageContentItem2 = (ImgLinkageContentItem) newData;
        return imgLinkageContentItem2 != null && imgLinkageContentItem.imageIndex == imgLinkageContentItem2.imageIndex;
    }

    public final void b(ImageView imageView) {
        TemplateImageItem templateImageItem = this.template;
        String strN = templateImageItem != null ? stm.a.n(templateImageItem) : null;
        if (strN == null || StringsKt.isBlank(strN)) {
            imageView.setImageBitmap(null);
            return;
        }
        hnp.d("ImgLinkageCrop", "bindPreview index=" + this.imageIndex + " path=" + strN + " sourceUri=" + this.template.getSourceUri() + " fg=" + this.template.getFgPath() + " bg=" + this.template.getBgPath() + " contentScale=" + this.template.getContentScale() + " tx=" + this.template.getContentTranslateX() + " ty=" + this.template.getContentTranslateY() + " view=" + this.template.getContentViewWidth() + "x" + this.template.getContentViewHeight() + " slotMask=" + this.slotMaskPath);
        StringBuilder sb = new StringBuilder();
        sb.append(this.template.getEditVersion());
        sb.append('_');
        String fgPath = this.template.getFgPath();
        if (fgPath == null) {
            fgPath = "";
        }
        sb.append(fgPath);
        sb.append('_');
        String bgPath = this.template.getBgPath();
        if (bgPath == null) {
            bgPath = "";
        }
        sb.append(bgPath);
        sb.append('_');
        String cover = this.template.getCover();
        if (cover == null) {
            cover = "";
        }
        sb.append(cover);
        sb.append('_');
        sb.append(this.template.getCutoutEnabled());
        sb.append('_');
        String bgColor = this.template.getBgColor();
        if (bgColor == null) {
            bgColor = "";
        }
        sb.append(bgColor);
        sb.append('_');
        sb.append(this.template.getStrokeParams().getEnabled());
        sb.append('_');
        sb.append(this.template.getContentScale());
        sb.append('_');
        sb.append(this.template.getContentTranslateX());
        sb.append('_');
        sb.append(this.template.getContentTranslateY());
        sb.append('_');
        sb.append(this.template.getContentViewWidth());
        sb.append('_');
        sb.append(this.template.getContentViewHeight());
        sb.append('_');
        String str = this.slotMaskPath;
        sb.append(str != null ? str : "");
        com.bumptech.glide.a.t(imageView.getContext()).x(strN).b0(Integer.MIN_VALUE).s0(new v4a(this.template.getContentScale(), this.template.getContentTranslateX(), this.template.getContentTranslateY(), this.slotMaskPath)).m0(new gcd(sb.toString())).o0(true).f(ta6.b).I0(imageView);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_item_template_image_content;
    }

    public final void c(TextView titleView, TextView subtitleView) {
        if (StringsKt.isBlank(this.title)) {
            titleView.setVisibility(8);
            titleView.setText("");
        } else {
            titleView.setVisibility(0);
            titleView.setText(this.title);
        }
        if (StringsKt.isBlank(this.subtitle)) {
            subtitleView.setVisibility(8);
            subtitleView.setText("");
        } else {
            subtitleView.setVisibility(0);
            subtitleView.setText(this.subtitle);
        }
    }

    /* renamed from: d, reason: from getter */
    public final int getImageIndex() {
        return this.imageIndex;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImgLinkageContentItem)) {
            return false;
        }
        ImgLinkageContentItem imgLinkageContentItem = (ImgLinkageContentItem) other;
        return this.imageIndex == imgLinkageContentItem.imageIndex && Intrinsics.areEqual(this.title, imgLinkageContentItem.title) && Intrinsics.areEqual(this.subtitle, imgLinkageContentItem.subtitle) && Intrinsics.areEqual(this.themeColorArgb, imgLinkageContentItem.themeColorArgb) && Intrinsics.areEqual(this.template, imgLinkageContentItem.template) && Intrinsics.areEqual(this.slotMaskPath, imgLinkageContentItem.slotMaskPath);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.imageIndex) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
        Integer num = this.themeColorArgb;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TemplateImageItem templateImageItem = this.template;
        int iHashCode3 = (iHashCode2 + (templateImageItem == null ? 0 : templateImageItem.hashCode())) * 31;
        String str = this.slotMaskPath;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.getView(com.heytap.health.watch.watchface.R$id.layout_content_card);
        TextView textView = (TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_item_title);
        TextView textView2 = (TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_item_subtitle);
        ImageView imageView = (ImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_img);
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(textView2);
        a(view, textView2);
        Intrinsics.checkNotNull(textView);
        c(textView, textView2);
        Intrinsics.checkNotNull(imageView);
        b(imageView);
    }

    @NotNull
    public String toString() {
        return "ImgLinkageContentItem(imageIndex=" + this.imageIndex + ", title=" + this.title + ", subtitle=" + this.subtitle + ", themeColorArgb=" + this.themeColorArgb + ", template=" + this.template + ", slotMaskPath=" + this.slotMaskPath + ")";
    }
}
