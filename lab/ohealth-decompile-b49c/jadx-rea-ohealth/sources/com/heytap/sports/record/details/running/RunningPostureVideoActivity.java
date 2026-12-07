package com.heytap.sports.record.details.running;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sporthealth.blib.weiget.player.IVideoListener;
import com.heytap.sporthealth.blib.weiget.player.IVideoPlayer;
import com.heytap.sporthealth.blib.weiget.player.PlayerView;
import com.heytap.sports.record.details.model.VideoRepository;
import com.heytap.sports.record.details.running.RunningPostureVideoActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qxn;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/RunningPostureVideoActivity")
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001.\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/heytap/sports/record/details/running/RunningPostureVideoActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "source", "", "Ja", "(Ljava/lang/String;)V", "", "isFullScreen", "()Z", "isNeedSetLandscape", "allowViewSizeControl", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "baseActivity", "configOrientationByScreen", "(Lcom/heytap/health/base/base/BaseActivity;)V", "onPause", Constants.JS_ACTION_ON_RESUME, "onDestroy", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoPlayer;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sporthealth/blib/weiget/player/IVideoPlayer;", "player", "j", "Ljava/lang/String;", "videoTitle", "Landroidx/lifecycle/MutableLiveData;", "", "k", "Landroidx/lifecycle/MutableLiveData;", "downloadProgressLivedata", CmcdData.STREAM_TYPE_LIVE, "downloadFinishLivedata", "Landroidx/compose/runtime/MutableState;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/compose/runtime/MutableState;", "isLoading", "Lkotlin/Function0;", "n", "Lkotlin/jvm/functions/Function0;", "onNavigationBack", "com/heytap/sports/record/details/running/RunningPostureVideoActivity$mPlayerListener$1", "o", "Lcom/heytap/sports/record/details/running/RunningPostureVideoActivity$mPlayerListener$1;", "mPlayerListener", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureVideoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureVideoActivity.kt\ncom/heytap/sports/record/details/running/RunningPostureVideoActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,202:1\n29#2:203\n1225#3,6:204\n1225#3,6:244\n1225#3,6:250\n1225#3,6:256\n1225#3,6:262\n69#4,5:210\n74#4:243\n78#4:272\n78#5,11:215\n91#5:271\n456#6,8:226\n464#6,3:240\n467#6,3:268\n3737#7,6:234\n*S KotlinDebug\n*F\n+ 1 RunningPostureVideoActivity.kt\ncom/heytap/sports/record/details/running/RunningPostureVideoActivity\n*L\n188#1:203\n102#1:204,6\n111#1:244,6\n119#1:250,6\n124#1:256,6\n138#1:262,6\n103#1:210,5\n103#1:243\n103#1:272\n103#1:215,11\n103#1:271\n103#1:226,8\n103#1:240,3\n103#1:268,3\n103#1:234,6\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningPostureVideoActivity extends BaseActivity {
    public static final int q = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public IVideoPlayer player;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String videoTitle;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> downloadProgressLivedata = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> downloadFinishLivedata = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isLoading = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onNavigationBack = new Function0() { // from class: com.oplus.aiunit.vision.jdh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RunningPostureVideoActivity.Ia(this.i);
        }
    };

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final RunningPostureVideoActivity$mPlayerListener$1 mPlayerListener = new IVideoListener() { // from class: com.heytap.sports.record.details.running.RunningPostureVideoActivity$mPlayerListener$1
        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onComplete() {
            f2b.o("RunningPostureVideoActi", "mPlayerListener onComplete");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), null, null, new RunningPostureVideoActivity$mPlayerListener$1$onComplete$1(this.a, null), 3, null);
        }

        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onPause() {
            f2b.o("RunningPostureVideoActi", "mPlayerListener onPause");
        }

        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onStart() {
            f2b.o("RunningPostureVideoActi", "mPlayerListener onStart");
            IVideoPlayer iVideoPlayer = this.a.player;
            if (iVideoPlayer != null) {
                iVideoPlayer.b(this.a.videoTitle, this.a.onNavigationBack);
            }
        }
    };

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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.running.RunningPostureVideoActivity$onCreate$1", f = "RunningPostureVideoActivity.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.running.RunningPostureVideoActivity$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ RunningPostureVideoActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, RunningPostureVideoActivity runningPostureVideoActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = runningPostureVideoActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VideoRepository videoRepository = new VideoRepository();
                String str = this.$url;
                VideoRepository.Companion aVar = VideoRepository.INSTANCE;
                String strA = aVar.a(str);
                String strB = aVar.b(this.this$0);
                RunningPostureVideoActivity runningPostureVideoActivity = this.this$0;
                MutableLiveData<Integer> mutableLiveData = runningPostureVideoActivity.downloadProgressLivedata;
                MutableLiveData<String> mutableLiveData2 = this.this$0.downloadFinishLivedata;
                this.label = 1;
                if (videoRepository.d(str, strA, strB, runningPostureVideoActivity, mutableLiveData, mutableLiveData2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ba(final RunningPostureVideoActivity runningPostureVideoActivity, final String str, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1793230127, i, -1, "com.heytap.sports.record.details.running.RunningPostureVideoActivity.onCreate.<anonymous> (RunningPostureVideoActivity.kt:101)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composer.updateRememberedValue(runningPostureVideoActivity.isLoading);
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), Color.INSTANCE.m2085getBlack0d7_KjU(), null, 2, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer, 6);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (runningPostureVideoActivity.isLoading.getValue().booleanValue()) {
                composer.startReplaceGroup(1930593827);
                boolean zChangedInstance = composer.changedInstance(runningPostureVideoActivity);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.kdh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RunningPostureVideoActivity.Ea(this.i, (Context) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                boolean zChangedInstance2 = composer.changedInstance(runningPostureVideoActivity);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ldh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RunningPostureVideoActivity.Fa(this.i, (FrameLayout) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                AndroidView_androidKt.AndroidView(function1, null, (Function1) objRememberedValue3, composer, 0, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1931225111);
                boolean zChangedInstance3 = composer.changedInstance(runningPostureVideoActivity);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.mdh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RunningPostureVideoActivity.Ca(this.i, (Context) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function1 function12 = (Function1) objRememberedValue4;
                boolean zChangedInstance4 = composer.changedInstance(runningPostureVideoActivity) | composer.changed(str);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue5 == companion.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.ndh
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RunningPostureVideoActivity.Da(this.i, str, (FrameLayout) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                AndroidView_androidKt.AndroidView(function12, null, (Function1) objRememberedValue5, composer, 0, 2);
                composer.endReplaceGroup();
            }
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

    public static final FrameLayout Ca(RunningPostureVideoActivity runningPostureVideoActivity, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = new FrameLayout(it);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Object obj = runningPostureVideoActivity.player;
        if (obj instanceof TextureView) {
            TextureView textureView = (TextureView) obj;
            if (textureView != null) {
                textureView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            }
            Object obj2 = runningPostureVideoActivity.player;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.TextureView");
            frameLayout.addView((TextureView) obj2);
        }
        return frameLayout;
    }

    public static final Unit Da(RunningPostureVideoActivity runningPostureVideoActivity, String str, FrameLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("RunningPostureVideoActi", "AndroidView update");
        IVideoPlayer iVideoPlayer = runningPostureVideoActivity.player;
        if (iVideoPlayer != null) {
            iVideoPlayer.setVideoListener(runningPostureVideoActivity.mPlayerListener);
        }
        runningPostureVideoActivity.Ja(str);
        return Unit.INSTANCE;
    }

    public static final FrameLayout Ea(RunningPostureVideoActivity runningPostureVideoActivity, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = new FrameLayout(it);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        IVideoPlayer iVideoPlayer = runningPostureVideoActivity.player;
        if (iVideoPlayer != null) {
            iVideoPlayer.a(frameLayout);
        }
        return frameLayout;
    }

    public static final Unit Fa(RunningPostureVideoActivity runningPostureVideoActivity, FrameLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("RunningPostureVideoActi", "AndroidView update(loading)");
        IVideoPlayer iVideoPlayer = runningPostureVideoActivity.player;
        if (iVideoPlayer != null) {
            iVideoPlayer.setDownloadProgress(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ga(RunningPostureVideoActivity runningPostureVideoActivity, Integer num) {
        IVideoPlayer iVideoPlayer;
        if (runningPostureVideoActivity.isLoading.getValue().booleanValue() && (iVideoPlayer = runningPostureVideoActivity.player) != null) {
            Intrinsics.checkNotNull(num);
            iVideoPlayer.setDownloadProgress(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ha(RunningPostureVideoActivity runningPostureVideoActivity, String str) {
        runningPostureVideoActivity.isLoading.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final Unit Ia(RunningPostureVideoActivity runningPostureVideoActivity) {
        runningPostureVideoActivity.finish();
        return Unit.INSTANCE;
    }

    private final void Ja(String source) {
        f2b.o("RunningPostureVideoActi", "play ");
        f2b.c("RunningPostureVideoActi", "play " + source);
        IVideoPlayer iVideoPlayer = this.player;
        if (iVideoPlayer != null) {
            try {
                iVideoPlayer.setUri(Uri.parse(source));
                iVideoPlayer.start();
            } catch (Exception e) {
                f2b.h("RunningPostureVideoActi", "play exception:" + e.getMessage(), e);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.u31
    public void configOrientationByScreen(@Nullable BaseActivity baseActivity) {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetLandscape() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        getWindow().addFlags(128);
        super.onCreate(savedInstanceState);
        qxn.d(this);
        Intent intent = getIntent();
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        String stringExtra = intent != null ? intent.getStringExtra("videoUrl") : null;
        Intent intent2 = getIntent();
        this.videoTitle = intent2 != null ? intent2.getStringExtra("videoTitle") : null;
        f2b.c("RunningPostureVideoActi", "url:" + stringExtra);
        if (stringExtra == null) {
            finish();
            return;
        }
        VideoRepository.Companion aVar = VideoRepository.INSTANCE;
        File file = new File(aVar.b(this) + "/" + aVar.a(stringExtra));
        if (!file.exists()) {
            this.isLoading.setValue(Boolean.TRUE);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(stringExtra, this, null), 3, null);
        }
        final String absolutePath = file.getAbsolutePath();
        f2b.o("RunningPostureVideoActi", "file:" + absolutePath);
        Intrinsics.checkNotNullExpressionValue(absolutePath, "apply(...)");
        this.player = new PlayerView(this, attributeSet, 2, objArr == true ? 1 : 0);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1793230127, true, new Function2() { // from class: com.oplus.aiunit.vision.gdh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RunningPostureVideoActivity.Ba(this.i, absolutePath, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        this.downloadProgressLivedata.observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hdh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunningPostureVideoActivity.Ga(this.i, (Integer) obj);
            }
        }));
        this.downloadFinishLivedata.observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.idh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunningPostureVideoActivity.Ha(this.i, (String) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IVideoPlayer iVideoPlayer = this.player;
        if (iVideoPlayer != null) {
            iVideoPlayer.release();
        }
        this.player = null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        MediaPlayer medalPlayer;
        super.onPause();
        IVideoPlayer iVideoPlayer = this.player;
        if (iVideoPlayer == null || (medalPlayer = iVideoPlayer.getMedalPlayer()) == null || !medalPlayer.isPlaying()) {
            return;
        }
        iVideoPlayer.pause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        MediaPlayer medalPlayer;
        super.onResume();
        IVideoPlayer iVideoPlayer = this.player;
        if (iVideoPlayer == null || (medalPlayer = iVideoPlayer.getMedalPlayer()) == null || medalPlayer.isPlaying()) {
            return;
        }
        iVideoPlayer.start();
    }
}
