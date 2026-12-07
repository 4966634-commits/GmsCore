package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupShareActivity;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.adi;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.egf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o3b;
import com.oplus.aiunit.vision.o8f;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.px9;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J-\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00050\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010-\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupShareActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/adi;", "<init>", "()V", "", "Ja", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Ha", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "Ea", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "Na", "Ca", "Aa", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "callBack", "xa", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "bitmap", "Ljava/io/File;", "Ma", "(Landroid/graphics/Bitmap;)Ljava/io/File;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/AssessmentRecord;", "mAssessmentData", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvNickName", CmcdData.STREAM_TYPE_LIVE, "tvDeviceName", CmcdData.OBJECT_TYPE_MANIFEST, "tvRecordTime", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "ivAvatar", "o", "Landroid/view/View;", "mCardView", "Landroidx/compose/ui/platform/ComposeView;", TtmlNode.TAG_P, "Landroidx/compose/ui/platform/ComposeView;", "mComposeContent", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupShareActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupShareActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,309:1\n1#2:310\n154#3:311\n74#4,6:312\n80#4:346\n84#4:359\n78#5,11:318\n91#5:358\n456#6,8:329\n464#6,3:343\n467#6,3:355\n3737#7,6:337\n1225#8,6:347\n1869#9,2:353\n95#10:360\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupShareActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupShareActivity\n*L\n159#1:311\n156#1:312,6\n156#1:346\n156#1:359\n156#1:318,11\n156#1:358\n156#1:329,8\n156#1:343,3\n156#1:355,3\n156#1:337,6\n170#1:347,6\n170#1:353,2\n255#1:360\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupShareActivity extends BaseActivity implements adi {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AssessmentRecord mAssessmentData;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIToolbar toolbar;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView tvNickName;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView tvDeviceName;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView tvRecordTime;

    /* renamed from: n, reason: from kotlin metadata */
    public ImageView ivAvatar;

    /* renamed from: o, reason: from kotlin metadata */
    public View mCardView;

    /* renamed from: p, reason: from kotlin metadata */
    public ComposeView mComposeContent;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupShareActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "", "KEY_INTENT_ASSESSMENT", "Ljava/lang/String;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupShareActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context mContext, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(record, "record");
            Intent intent = new Intent(mContext, (Class<?>) QuicklyCheckupShareActivity.class);
            intent.putExtra("KEY_INTENT_ASSESSMENT", record);
            mContext.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit Ba(QuicklyCheckupShareActivity quicklyCheckupShareActivity, Bitmap bitmap) {
        zci.d().e(quicklyCheckupShareActivity, bitmap, null);
        return Unit.INSTANCE;
    }

    public static final Unit Da(QuicklyCheckupShareActivity quicklyCheckupShareActivity, Bitmap bitmap) {
        File fileMa;
        if (bitmap != null && (fileMa = quicklyCheckupShareActivity.Ma(bitmap)) != null) {
            Uri uriForFile = FileProvider.getUriForFile(quicklyCheckupShareActivity, quicklyCheckupShareActivity.getPackageName() + ".provider", fileMa);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/pdf");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.addFlags(1);
            quicklyCheckupShareActivity.startActivity(Intent.createChooser(intent, ""));
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Fa(List list, QuicklyCheckupShareActivity quicklyCheckupShareActivity, AssessmentRecord assessmentRecord, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1136845401, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupShareActivity.initContent.<anonymous> (QuicklyCheckupShareActivity.kt:155)");
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            egf.f(list, composer, 0);
            composer.startReplaceGroup(102378520);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.hef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupShareActivity.Ga();
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Iterator<T> it = o8f.n(quicklyCheckupShareActivity, assessmentRecord, false, (Function0) objRememberedValue).iterator();
            while (it.hasNext()) {
                ((Function2) it.next()).invoke(composer, 0);
            }
            composer.endReplaceGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String Ga() {
        return "";
    }

    public static final Unit Ia(QuicklyCheckupShareActivity quicklyCheckupShareActivity, AccountUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        TextView textView = quicklyCheckupShareActivity.tvNickName;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
            textView = null;
        }
        textView.setText(userInfo.userName);
        xyg xygVar = new xyg();
        int i = R$drawable.lib_base_avatar_def;
        xyg xygVarO0 = xygVar.d0(i).j(i).o0(true);
        Intrinsics.checkNotNullExpressionValue(xygVarO0, "skipMemoryCache(...)");
        xyg xygVar2 = xygVarO0;
        String str = userInfo.avatarUrl;
        ImageView imageView2 = quicklyCheckupShareActivity.ivAvatar;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            imageView = imageView2;
        }
        m3a.g(quicklyCheckupShareActivity, str, imageView, xygVar2);
        return Unit.INSTANCE;
    }

    private final void Ja() {
        this.mAssessmentData = (AssessmentRecord) getIntent().getParcelableExtra("KEY_INTENT_ASSESSMENT");
    }

    public static final void Ka(QuicklyCheckupShareActivity quicklyCheckupShareActivity, View view) {
        quicklyCheckupShareActivity.Ca();
        u03.a.F();
    }

    public static final void La(QuicklyCheckupShareActivity quicklyCheckupShareActivity, View view) {
        quicklyCheckupShareActivity.Aa();
        u03.a.H();
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.toolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle("");
        COUIToolbar cOUIToolbar3 = this.toolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setBackgroundColor(Color.parseColor("#FAFAFA"));
        COUIToolbar cOUIToolbar4 = this.toolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        initToolbar(this, cOUIToolbar2, true);
        View viewFindViewById2 = findViewById(R$id.view_compose_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mComposeContent = (ComposeView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.constraint_card_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mCardView = viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_share_card_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_sports_share_base_nickname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvNickName = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_sports_share_base_devicename);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvDeviceName = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_record_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvRecordTime = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.btn_share);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cef
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuicklyCheckupShareActivity.Ka(this.i, view);
                }
            });
        }
        View viewFindViewById9 = findViewById(R$id.share_btn_save);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.def
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuicklyCheckupShareActivity.La(this.i, view);
                }
            });
        }
    }

    public static final Bitmap ya(QuicklyCheckupShareActivity quicklyCheckupShareActivity, Bitmap bitmap) {
        if (!ml0.o(quicklyCheckupShareActivity)) {
            return bitmap;
        }
        int iB = cc2.b(Color.parseColor("#FAFAFA"), 0.2f);
        f2b.n("CardiovascularShareActivity colorDark=" + iB);
        Paint paint = new Paint();
        paint.setColor(iB);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        Intrinsics.checkNotNull(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static final void za(Function1 function1, Bitmap bitmap) {
        f2b.b("CardiovascularShareActivity create bitmap for share successful, inner do share");
        function1.invoke(bitmap);
    }

    public final void Aa() {
        f2b.n("CardiovascularShareActivity start save() ");
        View view = this.mCardView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardView");
            view = null;
        }
        xa(view, new Function1() { // from class: com.oplus.aiunit.vision.fef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareActivity.Ba(this.i, (Bitmap) obj);
            }
        });
    }

    public final void Ca() {
        f2b.n("CardiovascularShareActivity start share() ");
        View view = this.mCardView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardView");
            view = null;
        }
        xa(view, new Function1() { // from class: com.oplus.aiunit.vision.gef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareActivity.Da(this.i, (Bitmap) obj);
            }
        });
    }

    public final void Ea(final AssessmentRecord data) {
        final List<String> listJ = com.heytap.health.cardiovascular.util.b.INSTANCE.j(this, data);
        ComposeView composeView = this.mComposeContent;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComposeContent");
            composeView = null;
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1136845401, true, new Function2() { // from class: com.oplus.aiunit.vision.bef
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupShareActivity.Fa(listJ, this, data, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void Ha() {
        String deviceName;
        bm.a().m().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.eef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareActivity.Ia(this.i, (AccountUserInfo) obj);
            }
        }));
        AssessmentRecord assessmentRecord = this.mAssessmentData;
        Intrinsics.checkNotNull(assessmentRecord);
        String dateTime = DateUtils.formatDateTime(this, assessmentRecord.getTimestamp(), NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
        TextView textView = this.tvRecordTime;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecordTime");
            textView = null;
        }
        textView.setText(getString(R$string.health_cardiovascular_measure_time, dateTime));
        b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
        AssessmentRecord assessmentRecord2 = this.mAssessmentData;
        Intrinsics.checkNotNull(assessmentRecord2);
        UserBodyInfo userBodyInfo = (UserBodyInfo) companion.u(assessmentRecord2.getUserBodyInfo(), UserBodyInfo.class);
        TextView textView3 = this.tvDeviceName;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDeviceName");
        } else {
            textView2 = textView3;
        }
        int i = R$string.health_cardiovascular_60s_checkup_device;
        if (userBodyInfo == null || (deviceName = userBodyInfo.getDeviceName()) == null) {
            deviceName = "";
        }
        textView2.setText(getString(i, deviceName));
    }

    public final File Ma(Bitmap bitmap) throws IOException {
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfoCreate = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), 1).create();
        Intrinsics.checkNotNullExpressionValue(pageInfoCreate, "create(...)");
        PdfDocument.Page pageStartPage = pdfDocument.startPage(pageInfoCreate);
        Intrinsics.checkNotNullExpressionValue(pageStartPage, "startPage(...)");
        pageStartPage.getCanvas().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        pdfDocument.finishPage(pageStartPage);
        File file = new File(getFilesDir(), "/SportHealth/LocalShare/");
        if (file.exists()) {
            f2b.v("QuicklyCheckupShareActivity", " saveBitmapToPdf cachePath is exist");
        } else if (!file.mkdirs()) {
            f2b.v("QuicklyCheckupShareActivity", " saveBitmapToPdf create dir failed!");
            return null;
        }
        File file2 = new File(file, "60sCheckup_" + i55.a(System.currentTimeMillis(), "yyyyMMdd_HHmmss") + ".pdf");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            pdfDocument.writeTo(fileOutputStream);
            pdfDocument.close();
            fileOutputStream.close();
            f2b.c("QuicklyCheckupShareActivity", " saveBitmapToPdf file path = " + file2.getPath());
            return file2;
        } catch (IOException e) {
            f2b.g("QuicklyCheckupShareActivity", " error " + e);
            return null;
        }
    }

    public final void Na() {
        float f = -oth.a(this, 105.6f - 10);
        boolean zO = ml0.o(this);
        View view = this.mCardView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardView");
            view = null;
        }
        view.setScaleX(0.8666f);
        view.setScaleY(0.8666f);
        view.setTranslationY(f);
        View viewFindViewById = findViewById(zO ? R$id.card_stroke_dark_mode : R$id.shadow_bg);
        View viewFindViewById2 = findViewById(!zO ? R$id.card_stroke_dark_mode : R$id.shadow_bg);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setScaleX(0.8666f);
            viewFindViewById.setScaleY(0.8666f);
            viewFindViewById.setTranslationY(f);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        Space space = (Space) findViewById(R$id.space_bottom);
        if (space != null) {
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            layoutParams.height = oth.a(space.getContext(), 109.2f);
            space.setLayoutParams(layoutParams);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cardiovascular_quickly_checkup_activity_share);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        Ja();
        initView();
        Ha();
        AssessmentRecord assessmentRecord = this.mAssessmentData;
        Intrinsics.checkNotNull(assessmentRecord);
        Ea(assessmentRecord);
        Na();
        u03.a.b0();
    }

    public final void xa(View view, final Function1<? super Bitmap, Unit> callBack) {
        new ojo.c(view).e(new px9() { // from class: com.oplus.aiunit.vision.ief
            @Override // com.oplus.aiunit.vision.px9
            public final Bitmap a(Bitmap bitmap) {
                return QuicklyCheckupShareActivity.ya(this.a, bitmap);
            }
        }).g(new o3b()).h(new ojo.d() { // from class: com.oplus.aiunit.vision.jef
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap) {
                QuicklyCheckupShareActivity.za(callBack, bitmap);
            }
        }).f().e();
    }
}
