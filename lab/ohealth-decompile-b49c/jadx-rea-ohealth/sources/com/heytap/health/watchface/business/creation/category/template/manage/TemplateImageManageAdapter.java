package com.heytap.health.watchface.business.creation.category.template.manage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.AspectDeviceLayout;
import com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageAdapter;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 i2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002jkB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u000bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0011¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u001d¢\u0006\u0004\b*\u0010'J\u001d\u0010-\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u000eJ\u0017\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103J#\u00107\u001a\u00060\u0002R\u00020\u00002\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u00020\u00112\n\u00109\u001a\u00060\u0002R\u00020\u00002\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010;J1\u0010?\u001a\u00020\u00112\n\u00109\u001a\u00060\u0002R\u00020\u00002\u0006\u0010/\u001a\u00020\t2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020\t0Ij\b\u0012\u0004\u0012\u00020\t`J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR0\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR0\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010WR*\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010h\u001a\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u001d\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010S\u001a\u0004\bf\u0010U\"\u0004\bg\u0010W¨\u0006l"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder;", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "y", "()I", "adapterPosition", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(I)I", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "previewView", "", "z", "(Lcom/coui/appcompat/imageview/COUIRoundImageView;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "newItems", "U", "(Ljava/util/List;)V", "D", "()Ljava/util/List;", "C", ExifInterface.LONGITUDE_EAST, "", UserInfo.SEX_FEMALE, "(I)Z", "item", UserInfo.SEX_OTHER, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "enabled", "P", "(Z)V", "G", "()Z", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()V", "B", "fromAdapterPosition", "toAdapterPosition", "H", "(II)Z", "position", "getItemViewType", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "parent", "viewType", "N", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder;", "holder", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder;I)V", "", "", "payloads", "J", "(Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder;ILjava/util/List;)V", "getItemCount", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "k", "Ljava/util/List;", "items", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/LinkedHashSet;", "selectedPositions", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "isDeleteMode", "Lkotlin/Function1;", "n", "Lkotlin/jvm/functions/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", ExifInterface.GPS_DIRECTION_TRUE, "(Lkotlin/jvm/functions/Function1;)V", "onSelectionChanged", "o", "getOnItemCountChanged", "R", "onItemCountChanged", "Lkotlin/Function0;", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function0;", "getOnAddClick", "()Lkotlin/jvm/functions/Function0;", "Q", "(Lkotlin/jvm/functions/Function0;)V", "onAddClick", "q", "getOnItemLongClick", "S", "onItemLongClick", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ImageViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageManageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageManageAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,338:1\n1563#2:339\n1634#2,3:340\n1869#2,2:343\n1563#2:345\n1634#2,3:346\n1#3:349\n200#4:350\n*S KotlinDebug\n*F\n+ 1 TemplateImageManageAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter\n*L\n71#1:339\n71#1:340,3\n120#1:343,2\n143#1:345\n143#1:346,3\n201#1:350\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateImageManageAdapter extends RecyclerView.Adapter<ImageViewHolder> {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateImageItem> items;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<Integer> selectedPositions;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isDeleteMode;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> onSelectionChanged;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> onItemCountChanged;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onAddClick;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function1<? super ImageViewHolder, Boolean> onItemLongClick;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter;Landroid/view/View;)V", "", "H", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "isSelected", "showSelection", "G", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZ)V", "J", "(ZZ)V", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "K", "()Lcom/coui/appcompat/imageview/COUIRoundImageView;", "previewView", "Landroid/widget/CheckBox;", "j", "Landroid/widget/CheckBox;", "checkBox", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateImageManageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageManageAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n200#2:339\n1#3:340\n*S KotlinDebug\n*F\n+ 1 TemplateImageManageAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/manage/TemplateImageManageAdapter$ImageViewHolder\n*L\n268#1:339\n*E\n"})
    public final class ImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final COUIRoundImageView previewView;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final CheckBox checkBox;
        public final /* synthetic */ TemplateImageManageAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageViewHolder(@NotNull TemplateImageManageAdapter templateImageManageAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = templateImageManageAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_manage_preview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.previewView = (COUIRoundImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.cb_manage_select);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.checkBox = (CheckBox) viewFindViewById2;
        }

        public final void G(@NotNull TemplateImageItem item, boolean isSelected, boolean showSelection) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.previewView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            TemplateImageManageAdapter templateImageManageAdapter = this.k;
            templateImageManageAdapter.z(this.previewView, templateImageManageAdapter.deviceInfo);
            I(item);
            J(isSelected, showSelection);
        }

        public final void H() {
            this.previewView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            TemplateImageManageAdapter templateImageManageAdapter = this.k;
            templateImageManageAdapter.z(this.previewView, templateImageManageAdapter.deviceInfo);
            Proto.DeviceInfo deviceInfo = this.k.deviceInfo;
            boolean z = (deviceInfo != null ? deviceInfo.getScreenType() : null) == Proto.ScreenType.SCREEN_TYPE_OVAL;
            if (z) {
                ViewParent parent = this.previewView.getParent().getParent();
                AspectDeviceLayout aspectDeviceLayout = (AspectDeviceLayout) (parent instanceof AspectDeviceLayout ? parent : null);
                if (aspectDeviceLayout != null) {
                    aspectDeviceLayout.setRatio(1.0f);
                }
            }
            this.previewView.setImageResource(z ? R$drawable.watch_face_flexible_add_photo : R$drawable.watch_face_template_s_add_photo);
            this.checkBox.setVisibility(8);
            this.checkBox.setChecked(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void I(TemplateImageItem item) {
            Bitmap origin = item.getOrigin();
            if (origin != null) {
                this.previewView.setImageBitmap(origin);
                return;
            }
            String userImagePath = item.getUserImagePath();
            if (userImagePath == null) {
                userImagePath = item.getPresetImagePath();
                if (userImagePath == null || StringsKt.isBlank(userImagePath)) {
                    userImagePath = null;
                }
                if (userImagePath == null) {
                    userImagePath = item.getFgPath();
                    if (userImagePath == null || StringsKt.isBlank(userImagePath)) {
                        userImagePath = null;
                    }
                    if (userImagePath == null) {
                        userImagePath = item.getBgPath();
                        if (userImagePath == null || StringsKt.isBlank(userImagePath)) {
                            userImagePath = null;
                        }
                        if (userImagePath == null && ((userImagePath = item.getSourceUri()) == null || StringsKt.isBlank(userImagePath))) {
                            userImagePath = null;
                        }
                    }
                }
            } else {
                if (StringsKt.isBlank(userImagePath)) {
                    userImagePath = null;
                }
                if (userImagePath == null) {
                }
            }
            if (userImagePath == null || StringsKt.isBlank(userImagePath)) {
                this.previewView.setImageDrawable(null);
                return;
            }
            String str = (StringsKt.startsWith$default(userImagePath, "content://", false, 2, (Object) null) || StringsKt.startsWith$default(userImagePath, "file://", false, 2, (Object) null)) ? null : userImagePath;
            Bitmap bitmapDecodeFile = str != null ? BitmapFactory.decodeFile(str) : null;
            if (bitmapDecodeFile != null) {
                this.previewView.setImageBitmap(bitmapDecodeFile);
            } else {
                Intrinsics.checkNotNull(com.bumptech.glide.a.t(this.k.context).x(userImagePath).c().I0(this.previewView));
            }
        }

        public final void J(boolean isSelected, boolean showSelection) {
            this.checkBox.setVisibility(showSelection ? 0 : 8);
            this.checkBox.setChecked(isSelected);
        }

        @NotNull
        /* renamed from: K, reason: from getter */
        public final COUIRoundImageView getPreviewView() {
            return this.previewView;
        }
    }

    public TemplateImageManageAdapter(@NotNull Context context, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.deviceInfo = deviceInfo;
        setHasStableIds(true);
        this.items = new ArrayList();
        this.selectedPositions = new LinkedHashSet<>();
    }

    public static final boolean K(TemplateImageManageAdapter templateImageManageAdapter, ImageViewHolder imageViewHolder, View view) {
        Function1<? super ImageViewHolder, Boolean> function1;
        return (templateImageManageAdapter.isDeleteMode || (function1 = templateImageManageAdapter.onItemLongClick) == null || !function1.invoke(imageViewHolder).booleanValue()) ? false : true;
    }

    public static final void L(TemplateImageManageAdapter templateImageManageAdapter, View view) {
        Function0<Unit> function0;
        if (templateImageManageAdapter.isDeleteMode || (function0 = templateImageManageAdapter.onAddClick) == null) {
            return;
        }
        function0.invoke();
    }

    public static final void M(TemplateImageManageAdapter templateImageManageAdapter, ImageViewHolder imageViewHolder, View view) {
        int bindingAdapterPosition;
        if (!templateImageManageAdapter.isDeleteMode || (bindingAdapterPosition = imageViewHolder.getBindingAdapterPosition()) == -1 || templateImageManageAdapter.F(bindingAdapterPosition)) {
            return;
        }
        int iA = templateImageManageAdapter.A(bindingAdapterPosition);
        if (templateImageManageAdapter.selectedPositions.contains(Integer.valueOf(iA))) {
            templateImageManageAdapter.selectedPositions.remove(Integer.valueOf(iA));
        } else {
            templateImageManageAdapter.selectedPositions.add(Integer.valueOf(iA));
        }
        templateImageManageAdapter.notifyItemChanged(bindingAdapterPosition, "payload_selection_only");
        Function1<? super Integer, Unit> function1 = templateImageManageAdapter.onSelectionChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(templateImageManageAdapter.selectedPositions.size()));
        }
    }

    public final int A(int adapterPosition) {
        return adapterPosition - y();
    }

    public final boolean B() {
        if (this.selectedPositions.isEmpty()) {
            return false;
        }
        Iterator it = CollectionsKt.sortedDescending(CollectionsKt.toList(this.selectedPositions)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0 && iIntValue < this.items.size()) {
                this.items.remove(iIntValue);
            }
        }
        this.selectedPositions.clear();
        notifyDataSetChanged();
        Function1<? super Integer, Unit> function1 = this.onSelectionChanged;
        if (function1 != null) {
            function1.invoke(0);
        }
        Function1<? super Integer, Unit> function12 = this.onItemCountChanged;
        if (function12 == null) {
            return true;
        }
        function12.invoke(Integer.valueOf(this.items.size()));
        return true;
    }

    public final int C() {
        return this.items.size();
    }

    @NotNull
    public final List<TemplateImageItem> D() {
        return CollectionsKt.toList(this.items);
    }

    public final int E() {
        return this.selectedPositions.size();
    }

    public final boolean F(int adapterPosition) {
        return y() > 0 && adapterPosition == 0;
    }

    public final boolean G() {
        return !this.items.isEmpty() && this.selectedPositions.size() == this.items.size();
    }

    public final boolean H(int fromAdapterPosition, int toAdapterPosition) {
        int iA;
        int iA2;
        if (F(fromAdapterPosition) || F(toAdapterPosition) || (iA = A(fromAdapterPosition)) == (iA2 = A(toAdapterPosition)) || iA < 0 || iA >= this.items.size() || iA2 < 0 || iA2 >= this.items.size()) {
            return false;
        }
        this.items.add(iA2, this.items.remove(iA));
        if (!this.selectedPositions.isEmpty()) {
            LinkedHashSet<Integer> linkedHashSet = this.selectedPositions;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue == iA) {
                    iIntValue = iA2;
                } else if (iA < iA2 && iA + 1 <= iIntValue && iIntValue <= iA2) {
                    iIntValue--;
                } else if (iA > iA2 && iA2 <= iIntValue && iIntValue < iA) {
                    iIntValue++;
                }
                arrayList.add(Integer.valueOf(iIntValue));
            }
            LinkedHashSet linkedHashSet2 = (LinkedHashSet) CollectionsKt.toCollection(arrayList, new LinkedHashSet());
            this.selectedPositions.clear();
            this.selectedPositions.addAll(linkedHashSet2);
        }
        notifyItemMoved(fromAdapterPosition, toAdapterPosition);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ImageViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (F(position)) {
            holder.H();
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hum
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TemplateImageManageAdapter.L(this.i, view);
                }
            };
            holder.getPreviewView().setClickable(true);
            holder.getPreviewView().setOnClickListener(onClickListener);
            holder.itemView.setOnClickListener(onClickListener);
            holder.itemView.setOnLongClickListener(null);
            holder.getPreviewView().setOnLongClickListener(null);
            return;
        }
        int iA = A(position);
        TemplateImageItem templateImageItem = this.items.get(iA);
        holder.G(templateImageItem, this.selectedPositions.contains(Integer.valueOf(iA)), this.isDeleteMode);
        Proto.DeviceInfo deviceInfo = this.deviceInfo;
        boolean z = (deviceInfo != null ? deviceInfo.getScreenType() : null) == Proto.ScreenType.SCREEN_TYPE_OVAL;
        ViewParent parent = holder.getPreviewView().getParent().getParent();
        if (!(parent instanceof AspectDeviceLayout)) {
            parent = null;
        }
        AspectDeviceLayout aspectDeviceLayout = (AspectDeviceLayout) parent;
        if (aspectDeviceLayout != null) {
            aspectDeviceLayout.h(templateImageItem);
            if (z) {
                aspectDeviceLayout.setRatio(1.0f);
            }
        }
        holder.getPreviewView().setOnClickListener(null);
        holder.getPreviewView().setClickable(false);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ium
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateImageManageAdapter.M(this.i, holder, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.jum
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return TemplateImageManageAdapter.K(this.i, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ImageViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        if (F(position)) {
            onBindViewHolder(holder, position);
        } else if (!payloads.contains("payload_selection_only")) {
            super.onBindViewHolder(holder, position, payloads);
        } else {
            holder.J(this.selectedPositions.contains(Integer.valueOf(A(position))), this.isDeleteMode);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public ImageViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_image_manage, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ImageViewHolder(this, viewInflate);
    }

    public final void O(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.items.add(0, item);
        if (!this.selectedPositions.isEmpty()) {
            LinkedHashSet<Integer> linkedHashSet = this.selectedPositions;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) it.next()).intValue() + 1));
            }
            LinkedHashSet linkedHashSet2 = (LinkedHashSet) CollectionsKt.toCollection(arrayList, new LinkedHashSet());
            this.selectedPositions.clear();
            this.selectedPositions.addAll(linkedHashSet2);
        }
        notifyItemInserted(y());
        Function1<? super Integer, Unit> function1 = this.onItemCountChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.items.size()));
        }
    }

    public final void P(boolean enabled) {
        if (this.isDeleteMode == enabled) {
            return;
        }
        this.isDeleteMode = enabled;
        if (!enabled) {
            this.selectedPositions.clear();
            Function1<? super Integer, Unit> function1 = this.onSelectionChanged;
            if (function1 != null) {
                function1.invoke(0);
            }
        }
        if (enabled) {
            notifyItemRemoved(0);
            if (this.items.isEmpty()) {
                return;
            }
            notifyItemRangeChanged(0, this.items.size(), "payload_selection_only");
            return;
        }
        notifyItemInserted(0);
        if (this.items.isEmpty()) {
            return;
        }
        notifyItemRangeChanged(1, this.items.size(), "payload_selection_only");
    }

    public final void Q(@Nullable Function0<Unit> function0) {
        this.onAddClick = function0;
    }

    public final void R(@Nullable Function1<? super Integer, Unit> function1) {
        this.onItemCountChanged = function1;
    }

    public final void S(@Nullable Function1<? super ImageViewHolder, Boolean> function1) {
        this.onItemLongClick = function1;
    }

    public final void T(@Nullable Function1<? super Integer, Unit> function1) {
        this.onSelectionChanged = function1;
    }

    public final void U(@NotNull List<TemplateImageItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items.clear();
        this.items.addAll(newItems);
        this.selectedPositions.clear();
        notifyDataSetChanged();
        Function1<? super Integer, Unit> function1 = this.onSelectionChanged;
        if (function1 != null) {
            function1.invoke(0);
        }
        Function1<? super Integer, Unit> function12 = this.onItemCountChanged;
        if (function12 != null) {
            function12.invoke(Integer.valueOf(this.items.size()));
        }
    }

    public final void V() {
        if (this.items.isEmpty()) {
            return;
        }
        if (G()) {
            this.selectedPositions.clear();
        } else {
            this.selectedPositions.clear();
            CollectionsKt.addAll(this.selectedPositions, CollectionsKt.getIndices(this.items));
        }
        if (!this.items.isEmpty()) {
            notifyItemRangeChanged(y(), this.items.size(), "payload_selection_only");
        }
        Function1<? super Integer, Unit> function1 = this.onSelectionChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.selectedPositions.size()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.items.size() + y();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[PHI: r5
  0x002c: PHI (r5v9 java.lang.String) = (r5v4 java.lang.String), (r5v7 java.lang.String), (r5v8 java.lang.String), (r5v10 java.lang.String) binds: [B:24:0x003c, B:31:0x004c, B:35:0x0058, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getItemId(int position) {
        if (F(position)) {
            return Long.MIN_VALUE;
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(this.items, A(position));
        if (templateImageItem == null) {
            return -1L;
        }
        String widgetId = templateImageItem.getWidgetId();
        String str = null;
        if (widgetId == null) {
            widgetId = templateImageItem.getSourceUri();
            if (widgetId == null || StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId != null) {
                str = widgetId;
            } else {
                widgetId = templateImageItem.getUserImagePath();
                if (widgetId == null || StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null || ((widgetId = templateImageItem.getFgPath()) != null && !StringsKt.isBlank(widgetId))) {
                }
            }
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null) {
            }
        }
        long jHashCode = str != null ? str.hashCode() : System.identityHashCode(templateImageItem);
        if (jHashCode == -1) {
            return 0L;
        }
        return jHashCode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !F(position) ? 1 : 0;
    }

    public final int y() {
        return !this.isDeleteMode ? 1 : 0;
    }

    public final void z(COUIRoundImageView previewView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            previewView.setType(1);
            previewView.setBorderRectRadius(oth.a(this.context, 20.0f));
        } else if (deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            previewView.setType(0);
        } else {
            previewView.setType(1);
            previewView.setBorderRectRadius(oth.a(this.context, 20.0f));
        }
    }
}
