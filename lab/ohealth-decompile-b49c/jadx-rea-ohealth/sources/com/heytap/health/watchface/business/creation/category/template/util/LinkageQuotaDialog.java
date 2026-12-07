package com.heytap.health.watchface.business.creation.category.template.util;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.a;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$string;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iop;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.wdd;
import com.support.panel.R$style;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u0012\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u0017*\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "w", "()V", "x", "B", "", "recordUnique", "D", "(Ljava/lang/String;)V", "H", "Landroid/view/View;", DBHealthReviewPlan.TITLE, UserInfo.SEX_FEMALE, "(Landroid/view/View;Ljava/lang/String;)V", "v", "t", "", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "selectedRows", "u", "(Ljava/util/List;)V", "deviceMac", "Lcom/oplus/aiunit/vision/ufl;", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ufl;", "Lcom/oplus/aiunit/vision/dc4;", "record", "storeHelper", "q", "(Lcom/oplus/aiunit/vision/dc4;Ljava/lang/String;Lcom/oplus/aiunit/vision/ufl;)V", "Lcom/oplus/aiunit/vision/u51;", "dataManager", "G", "(Lcom/oplus/aiunit/vision/dc4;Lcom/oplus/aiunit/vision/u51;)Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/dc4;Ljava/lang/String;)Lcom/oplus/aiunit/vision/dc4;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "lastClickBackKeyTime", "j", "Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter;", "adapter", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/View;", "rootView", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/button/COUIButton;", "deleteButton", "n", "Ljava/util/List;", "dataRows", "o", "b", "LinkageQuotaAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageQuotaDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1563#2:397\n1634#2,3:398\n1788#2,4:401\n774#2:405\n865#2,2:406\n1563#2:408\n1634#2,3:409\n1563#2:413\n1634#2,3:414\n1#3:412\n*S KotlinDebug\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog\n*L\n159#1:397\n159#1:398,3\n171#1:401,4\n197#1:405\n197#1:406,2\n202#1:408\n202#1:409,3\n132#1:413\n132#1:414,3\n*E\n"})
/* loaded from: classes2.dex */
public final class LinkageQuotaDialog extends COUIBottomSheetDialog {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public long lastClickBackKeyTime;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String deviceMac;

    /* renamed from: k, reason: from kotlin metadata */
    public LinkageQuotaAdapter adapter;

    /* renamed from: l, reason: from kotlin metadata */
    public View rootView;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public COUIButton deleteButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public List<LinkageQuotaRow> dataRows;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001$B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00072\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lkotlin/Function1;", "", "", "onRowClick", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "data", "submitList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder;", "holder", "position", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "j", "Lkotlin/jvm/functions/Function1;", "", "k", "Ljava/util/List;", "items", "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LinkageQuotaAdapter extends RecyclerView.Adapter<ViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public final Proto.DeviceInfo deviceInfo;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Function1<String, Unit> onRowClick;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final List<LinkageQuotaRow> items;

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "", "", "onRowClick", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "position", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "row", "I", "(ILcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "j", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "previewView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "nameView", CmcdData.STREAM_TYPE_LIVE, "currentTag", "Lcom/coui/appcompat/checkbox/COUICheckBox;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/checkbox/COUICheckBox;", "checkBox", "n", "Landroid/view/View;", "lineView", "o", "Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "currentRow", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLinkageQuotaDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,396:1\n256#2,2:397\n*S KotlinDebug\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$LinkageQuotaAdapter$ViewHolder\n*L\n371#1:397,2\n*E\n"})
        public final class ViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final Function1<String, Unit> onRowClick;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final WfPreviewImageView previewView;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final TextView nameView;

            /* renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final TextView currentTag;

            /* renamed from: m, reason: from kotlin metadata */
            @NotNull
            public final COUICheckBox checkBox;

            /* renamed from: n, reason: from kotlin metadata */
            @NotNull
            public final View lineView;

            /* renamed from: o, reason: from kotlin metadata */
            @Nullable
            public LinkageQuotaRow currentRow;
            public final /* synthetic */ LinkageQuotaAdapter p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ViewHolder(@NotNull LinkageQuotaAdapter linkageQuotaAdapter, @NotNull View itemView, Function1<? super String, Unit> onRowClick) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(onRowClick, "onRowClick");
                this.p = linkageQuotaAdapter;
                this.onRowClick = onRowClick;
                View viewFindViewById = itemView.findViewById(R$id.iv_watch_face);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                WfPreviewImageView wfPreviewImageView = (WfPreviewImageView) viewFindViewById;
                this.previewView = wfPreviewImageView;
                View viewFindViewById2 = itemView.findViewById(R$id.tv_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.nameView = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.tv_small_tag);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.currentTag = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.cb_theme);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById4;
                this.checkBox = cOUICheckBox;
                View viewFindViewById5 = itemView.findViewById(R$id.divider_line);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.lineView = viewFindViewById5;
                if (linkageQuotaAdapter.deviceInfo != null) {
                    wfPreviewImageView.setDeviceInfo(linkageQuotaAdapter.deviceInfo);
                }
                cOUICheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lva
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkageQuotaDialog.LinkageQuotaAdapter.ViewHolder.H(this.i, view);
                    }
                });
            }

            public static final void H(ViewHolder viewHolder, View view) {
                LinkageQuotaRow linkageQuotaRow = viewHolder.currentRow;
                if (linkageQuotaRow == null || linkageQuotaRow.getIsCurrent()) {
                    return;
                }
                Function1<String, Unit> function1 = viewHolder.onRowClick;
                String uniqueFlag = linkageQuotaRow.getRecord().b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                function1.invoke(uniqueFlag);
            }

            public final void I(int position, @NotNull LinkageQuotaRow row) {
                Intrinsics.checkNotNullParameter(row, "row");
                this.currentRow = row;
                this.nameView.setText(row.getTitle());
                this.currentTag.setVisibility(row.getIsCurrent() ? 0 : 8);
                this.checkBox.setEnabled(!row.getIsCurrent());
                this.lineView.setVisibility(position != this.p.getItemCount() + (-1) ? 0 : 8);
                this.checkBox.setState(row.getIsSelected() ? 2 : 0);
                String previewPath = row.getPreviewPath();
                if (previewPath == null || StringsKt.isBlank(previewPath)) {
                    a.u(this.previewView).l(this.previewView);
                    this.previewView.setImageResource(R$drawable.watch_face_rs_default_img);
                } else {
                    hxg<Drawable> hxgVarU = a.u(this.previewView).u(new File(row.getPreviewPath()));
                    int i = R$drawable.watch_face_rs_default_img;
                    Intrinsics.checkNotNull(hxgVarU.d0(i).j(i).I0(this.previewView));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LinkageQuotaAdapter(@Nullable Proto.DeviceInfo deviceInfo, @NotNull Function1<? super String, Unit> onRowClick) {
            Intrinsics.checkNotNullParameter(onRowClick, "onRowClick");
            this.deviceInfo = deviceInfo;
            this.onRowClick = onRowClick;
            this.items = new ArrayList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size();
        }

        public final void submitList(@NotNull List<LinkageQuotaRow> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.items.clear();
            this.items.addAll(data);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.I(position, this.items.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_linkage_quota, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ViewHolder(this, viewInflate, this.onRowClick);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ List<LinkageQuotaRow> j;

        public c(List<LinkageQuotaRow> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LinkageQuotaDialog.this.u(this.j);
            LinkageQuotaDialog.this.v();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public static final d<T> i = new d<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.g("LinkageQuotaDialog", "deleteSelectedRows fail: " + error.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<LinkageQuotaRow> list) {
            LinkageQuotaDialog linkageQuotaDialog = LinkageQuotaDialog.this;
            Intrinsics.checkNotNull(list);
            linkageQuotaDialog.dataRows = list;
            LinkageQuotaAdapter linkageQuotaAdapter = LinkageQuotaDialog.this.adapter;
            if (linkageQuotaAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                linkageQuotaAdapter = null;
            }
            linkageQuotaAdapter.submitList(list);
            LinkageQuotaDialog.this.H();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.g("LinkageQuotaDialog", "loadRows fail: " + error.getMessage());
            LinkageQuotaDialog.this.dataRows = CollectionsKt.emptyList();
            LinkageQuotaAdapter linkageQuotaAdapter = LinkageQuotaDialog.this.adapter;
            if (linkageQuotaAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                linkageQuotaAdapter = null;
            }
            linkageQuotaAdapter.submitList(CollectionsKt.emptyList());
            LinkageQuotaDialog.this.H();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkageQuotaDialog(@NotNull Context context) {
        super(context, R$style.DefaultBottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataRows = CollectionsKt.emptyList();
        x();
    }

    public static final void A(LinkageQuotaDialog linkageQuotaDialog, View view) {
        linkageQuotaDialog.t();
    }

    public static final List C(LinkageQuotaDialog linkageQuotaDialog) {
        u51 u51VarK = onp.l().k(linkageQuotaDialog.deviceMac);
        if (u51VarK == null) {
            hnp.g("LinkageQuotaDialog", "dataManager is empty.");
            return CollectionsKt.emptyList();
        }
        List<dc4> listN = eb4.a().n(linkageQuotaDialog.deviceMac);
        Intrinsics.checkNotNullExpressionValue(listN, "queryLinkageList(...)");
        List<dc4> list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (dc4 dc4Var : list) {
            Intrinsics.checkNotNull(dc4Var);
            arrayList.add(linkageQuotaDialog.G(dc4Var, u51VarK));
        }
        return arrayList;
    }

    public static final void r(File file, LinkageQuotaDialog linkageQuotaDialog, String str) {
        Object objM4889constructorimpl;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        File file2 = new File(str);
        if (file2.exists()) {
            if (file != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(file2.getCanonicalFile());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                File file3 = (File) objM4889constructorimpl;
                if (file3 == null) {
                    return;
                }
                String path = file.getPath();
                if (Intrinsics.areEqual(file3, file)) {
                    return;
                }
                String path2 = file3.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                if (StringsKt.startsWith$default(path2, path + File.separator, false, 2, (Object) null)) {
                    return;
                }
            }
            ep7.a.h(file2);
            hnp.d("LinkageQuotaDialog", "cleanupLocalTemplate deleted orphan=" + file2.getPath());
        }
    }

    private final void w() {
        this.deviceMac = lo4.managerApi.getCurrentConnectId();
        u51 u51VarK = onp.l().k(this.deviceMac);
        this.adapter = new LinkageQuotaAdapter(u51VarK != null ? u51VarK.h() : null, new LinkageQuotaDialog$initData$1(this));
        final int iA = oth.a(getContext(), 420.0f);
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewFindViewById = view.findViewById(R$id.rv_linkage_quota);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        final Context context = getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog$initData$2
            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void setMeasuredDimension(Rect childrenBounds, int wSpec, int hSpec) {
                Intrinsics.checkNotNullParameter(childrenBounds, "childrenBounds");
                super.setMeasuredDimension(childrenBounds, wSpec, View.MeasureSpec.makeMeasureSpec(iA, Integer.MIN_VALUE));
            }
        });
        LinkageQuotaAdapter linkageQuotaAdapter = this.adapter;
        if (linkageQuotaAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            linkageQuotaAdapter = null;
        }
        recyclerView.setAdapter(linkageQuotaAdapter);
        recyclerView.setItemAnimator(null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog$initData$3

            /* renamed from: a, reason: from kotlin metadata */
            public final int padding;

            {
                this.padding = oth.a(this.getContext(), 1.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                outRect.top = parent.getChildAdapterPosition(view2) != 0 ? this.padding : 0;
            }
        });
        B();
    }

    public static final boolean y(LinkageQuotaDialog linkageQuotaDialog, View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return true;
        }
        linkageQuotaDialog.dismiss();
        return true;
    }

    public static final boolean z(LinkageQuotaDialog linkageQuotaDialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent == null || keyEvent.getAction() != 1 || System.currentTimeMillis() - linkageQuotaDialog.lastClickBackKeyTime > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return false;
        }
        linkageQuotaDialog.setCancelable(true);
        return false;
    }

    public final void B() {
        ((wdd) ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.kva
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LinkageQuotaDialog.C(this.i);
            }
        }).D0(pz8.a()).h0(oc0.b()).P0(kfh.b(this))).b(new e(), new f());
    }

    public final void D(String recordUnique) {
        List<LinkageQuotaRow> list = this.dataRows;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LinkageQuotaRow linkageQuotaRowB : list) {
            if (Intrinsics.areEqual(linkageQuotaRowB.getRecord().b, recordUnique) && !linkageQuotaRowB.getIsCurrent()) {
                linkageQuotaRowB = LinkageQuotaRow.b(linkageQuotaRowB, null, null, null, false, !linkageQuotaRowB.getIsSelected(), 15, null);
            }
            arrayList.add(linkageQuotaRowB);
        }
        this.dataRows = arrayList;
        LinkageQuotaAdapter linkageQuotaAdapter = this.adapter;
        if (linkageQuotaAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            linkageQuotaAdapter = null;
        }
        linkageQuotaAdapter.submitList(this.dataRows);
        H();
    }

    public final ufl E(String deviceMac) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            u51 u51VarK = onp.l().k(deviceMac);
            objM4889constructorimpl = Result.m4889constructorimpl(u51VarK != null ? u51VarK.n() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        ufl uflVar = (ufl) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        return uflVar == null ? new ufl(p6b.a(deviceMac)) : uflVar;
    }

    public final void F(View view, String str) {
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.normal_bottom_sheet_toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(str);
            cOUIToolbar.setTitleTextColor(cOUIToolbar.getContext().getColor(R$color.watch_face_base_white));
            cOUIToolbar.setIsTitleCenterStyle(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkageQuotaRow G(dc4 dc4Var, u51 u51Var) {
        String wfName;
        File file;
        BaseWatchFaceBean baseWatchFaceBeanA = nto.a(u51Var, dc4Var.b);
        if (baseWatchFaceBeanA == null || (wfName = baseWatchFaceBeanA.getAdaptedLangWfName()) == null) {
            if (baseWatchFaceBeanA == null || (wfName = baseWatchFaceBeanA.getWfName()) == null || StringsKt.isBlank(wfName)) {
                wfName = null;
            }
            if (wfName == null && (wfName = dc4Var.k) == null) {
                wfName = "";
            }
        } else {
            if (StringsKt.isBlank(wfName)) {
                wfName = null;
            }
            if (wfName == null) {
            }
        }
        String str = wfName;
        String str2 = dc4Var.d;
        if (str2 == null) {
            file = null;
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                file = new File(str2);
                if (!file.exists()) {
                }
            }
        }
        return new LinkageQuotaRow(dc4Var, str, file != null ? file.getAbsolutePath() : null, baseWatchFaceBeanA != null && baseWatchFaceBeanA.isCurrent(), false, 16, null);
    }

    public final void H() {
        int i;
        List<LinkageQuotaRow> list = this.dataRows;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (LinkageQuotaRow linkageQuotaRow : list) {
                if (linkageQuotaRow.getIsSelected() && !linkageQuotaRow.getIsCurrent() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        COUIButton cOUIButton = this.deleteButton;
        if (cOUIButton != null) {
            cOUIButton.setEnabled(i > 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(dc4 record, String deviceMac, ufl storeHelper) {
        File fileM4889constructorimpl;
        String str = record.k;
        File file = (str == null || StringsKt.isBlank(str)) ? null : new File(storeHelper.E(), str);
        if (file != null) {
            ep7.a.h(file);
            hnp.d("LinkageQuotaDialog", "cleanupLocalTemplate deleted packDir=" + file.getPath());
        }
        if (file != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                fileM4889constructorimpl = Result.m4889constructorimpl(file.getCanonicalFile());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                fileM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            file = Result.m4895isFailureimpl(fileM4889constructorimpl) ? null : fileM4889constructorimpl;
        }
        r(file, this, record.d);
        r(file, this, record.c);
        if (str == null || StringsKt.isBlank(str)) {
            eb4.a().p(s(record, deviceMac));
        } else {
            eb4.a().delete(deviceMac, str);
        }
    }

    public final dc4 s(dc4 dc4Var, String str) {
        dc4 dc4Var2 = new dc4();
        dc4Var2.a = str;
        dc4Var2.b = dc4Var.b;
        return dc4Var2;
    }

    public final void t() {
        if (!lo4.managerApi.isCurrentConnected()) {
            iin.e(getContext().getString(R$string.lib_base_device_disconnected_retry_later));
            hnp.g("LinkageQuotaDialog", "deleteSelectedRows failed: device disconnected");
            return;
        }
        List<LinkageQuotaRow> list = this.dataRows;
        ArrayList<LinkageQuotaRow> arrayList = new ArrayList();
        for (Object obj : list) {
            LinkageQuotaRow linkageQuotaRow = (LinkageQuotaRow) obj;
            if (linkageQuotaRow.getIsSelected() && !linkageQuotaRow.getIsCurrent()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            H();
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (LinkageQuotaRow linkageQuotaRow2 : arrayList) {
            BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
            baseWatchFaceBean.setWfUnique(linkageQuotaRow2.getRecord().b);
            arrayList2.add(baseWatchFaceBean);
        }
        ((wdd) iop.v(arrayList2).D0(pz8.a()).h0(oc0.b()).P0(kfh.b(this))).b(new c(arrayList), d.i);
    }

    public final void u(List<LinkageQuotaRow> selectedRows) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new LinkageQuotaDialog$deleteWatchFaceFiles$1(this, selectedRows, null), 3, null);
    }

    public final void v() {
        dismiss();
    }

    public final void x() {
        View view = null;
        View viewInflate = getLayoutInflater().inflate(R$layout.watch_face_dialog_linkage_quota_guidance, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        setContentView(viewInflate);
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        String string = getContext().getString(com.heytap.health.watch.watchface.R$string.watch_face_linkage_quota_sheet_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        F(view2, string);
        setIsShowInMaxHeight(false);
        showDragView();
        this.lastClickBackKeyTime = 0L;
        setOutSideViewTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.hva
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return LinkageQuotaDialog.y(this.i, view3, motionEvent);
            }
        });
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.iva
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return LinkageQuotaDialog.z(this.i, dialogInterface, i, keyEvent);
            }
        });
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view3;
        }
        COUIButton cOUIButton = (COUIButton) view.findViewById(R$id.btn_delete);
        this.deleteButton = cOUIButton;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jva
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    LinkageQuotaDialog.A(this.i, view4);
                }
            });
        }
        w();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "", "Lcom/oplus/aiunit/vision/dc4;", "record", "", DBHealthReviewPlan.TITLE, "previewPath", "", "isCurrent", "isSelected", "<init>", "(Lcom/oplus/aiunit/vision/dc4;Ljava/lang/String;Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/dc4;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/dc4;", "d", "()Lcom/oplus/aiunit/vision/dc4;", "b", "Ljava/lang/String;", "e", "c", "Z", "f", "()Z", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog$b, reason: from toString */
    public static final /* data */ class LinkageQuotaRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final dc4 record;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String previewPath;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isCurrent;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        public LinkageQuotaRow(@NotNull dc4 record, @NotNull String title, @Nullable String str, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(title, "title");
            this.record = record;
            this.title = title;
            this.previewPath = str;
            this.isCurrent = z;
            this.isSelected = z2;
        }

        public static /* synthetic */ LinkageQuotaRow b(LinkageQuotaRow linkageQuotaRow, dc4 dc4Var, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                dc4Var = linkageQuotaRow.record;
            }
            if ((i & 2) != 0) {
                str = linkageQuotaRow.title;
            }
            if ((i & 4) != 0) {
                str2 = linkageQuotaRow.previewPath;
            }
            if ((i & 8) != 0) {
                z = linkageQuotaRow.isCurrent;
            }
            if ((i & 16) != 0) {
                z2 = linkageQuotaRow.isSelected;
            }
            boolean z3 = z2;
            String str3 = str2;
            return linkageQuotaRow.a(dc4Var, str, str3, z, z3);
        }

        @NotNull
        public final LinkageQuotaRow a(@NotNull dc4 record, @NotNull String title, @Nullable String previewPath, boolean isCurrent, boolean isSelected) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(title, "title");
            return new LinkageQuotaRow(record, title, previewPath, isCurrent, isSelected);
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final String getPreviewPath() {
            return this.previewPath;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final dc4 getRecord() {
            return this.record;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkageQuotaRow)) {
                return false;
            }
            LinkageQuotaRow linkageQuotaRow = (LinkageQuotaRow) other;
            return Intrinsics.areEqual(this.record, linkageQuotaRow.record) && Intrinsics.areEqual(this.title, linkageQuotaRow.title) && Intrinsics.areEqual(this.previewPath, linkageQuotaRow.previewPath) && this.isCurrent == linkageQuotaRow.isCurrent && this.isSelected == linkageQuotaRow.isSelected;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsCurrent() {
            return this.isCurrent;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public int hashCode() {
            int iHashCode = ((this.record.hashCode() * 31) + this.title.hashCode()) * 31;
            String str = this.previewPath;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isCurrent)) * 31) + Boolean.hashCode(this.isSelected);
        }

        @NotNull
        public String toString() {
            return "LinkageQuotaRow(record=" + this.record + ", title=" + this.title + ", previewPath=" + this.previewPath + ", isCurrent=" + this.isCurrent + ", isSelected=" + this.isSelected + ")";
        }

        public /* synthetic */ LinkageQuotaRow(dc4 dc4Var, String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(dc4Var, str, str2, z, (i & 16) != 0 ? false : z2);
        }
    }
}
