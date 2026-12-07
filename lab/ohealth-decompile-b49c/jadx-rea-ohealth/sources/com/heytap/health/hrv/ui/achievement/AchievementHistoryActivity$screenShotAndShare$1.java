package com.heytap.health.hrv.ui.achievement;

import android.graphics.Bitmap;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.ui.achievement.e;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.z45;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity$screenShotAndShare$1", f = "AchievementHistoryActivity.kt", i = {0, 0}, l = {263}, m = "invokeSuspend", n = {"titleText", "dateText"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class AchievementHistoryActivity$screenShotAndShare$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AchievementHistoryActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity$screenShotAndShare$1$1", f = "AchievementHistoryActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAchievementHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementHistoryActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity$screenShotAndShare$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n1869#2,2:406\n*S KotlinDebug\n*F\n+ 1 AchievementHistoryActivity.kt\ncom/heytap/health/hrv/ui/achievement/AchievementHistoryActivity$screenShotAndShare$1$1\n*L\n265#1:406,2\n*E\n"})
    /* renamed from: com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity$screenShotAndShare$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $dateText;
        final /* synthetic */ Ref.ObjectRef<String> $titleText;
        int label;
        final /* synthetic */ AchievementHistoryActivity this$0;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/hrv/ui/achievement/AchievementHistoryActivity$screenShotAndShare$1$1$a", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "Landroid/graphics/Bitmap;", "bitmap", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.hrv.ui.achievement.AchievementHistoryActivity$screenShotAndShare$1$1$a */
        public static final class a implements e.a {
            public final /* synthetic */ AchievementHistoryActivity a;

            public a(AchievementHistoryActivity achievementHistoryActivity) {
                this.a = achievementHistoryActivity;
            }

            @Override // com.heytap.health.hrv.ui.achievement.e.a
            public void a(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                AchievementHistoryActivity achievementHistoryActivity = this.a;
                Intrinsics.checkNotNull(bitmapCreateBitmap);
                achievementHistoryActivity.Ha("VIEW_SHOT_MGS_CHART_LIST", bitmapCreateBitmap);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AchievementHistoryActivity achievementHistoryActivity, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = achievementHistoryActivity;
            this.$titleText = objectRef;
            this.$dateText = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$titleText, this.$dateText, continuation);
        }

        /* JADX WARN: Type inference failed for: r4v13, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v17, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v9, types: [T, java.lang.Object, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Class cls = (Class) this.this$0.fragmentList.get(this.this$0.fragmentPosition);
            List<Fragment> fragments = this.this$0.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Ref.ObjectRef<String> objectRef = this.$titleText;
            AchievementHistoryActivity achievementHistoryActivity = this.this$0;
            Ref.ObjectRef<String> objectRef2 = this.$dateText;
            for (ActivityResultCaller activityResultCaller : fragments) {
                if (Intrinsics.areEqual(activityResultCaller.getClass(), cls)) {
                    if (activityResultCaller instanceof AchievementDayFragment) {
                        ?? string = achievementHistoryActivity.getString(R$string.health_hrv_share_title_day);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        objectRef.element = string;
                        ?? H = z45.H(((AchievementDayFragment) activityResultCaller).getMLocalDate());
                        Intrinsics.checkNotNullExpressionValue(H, "xxYxxMxxD(...)");
                        objectRef2.element = H;
                    } else if (activityResultCaller instanceof AchMonthDetailFragmentV2) {
                        ?? string2 = achievementHistoryActivity.getString(R$string.health_hrv_share_title_month);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        objectRef.element = string2;
                        ?? G = z45.G(((AchMonthDetailFragmentV2) activityResultCaller).getMLocalDate());
                        Intrinsics.checkNotNullExpressionValue(G, "xxYxxM(...)");
                        objectRef2.element = G;
                    }
                    e eVar = activityResultCaller instanceof e ? (e) activityResultCaller : null;
                    if (eVar != null) {
                        eVar.getScreenShot(new a(achievementHistoryActivity));
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementHistoryActivity$screenShotAndShare$1(AchievementHistoryActivity achievementHistoryActivity, Continuation<? super AchievementHistoryActivity$screenShotAndShare$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementHistoryActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementHistoryActivity$screenShotAndShare$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = "";
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef4.element = "";
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, objectRef3, objectRef4, null);
            this.L$0 = objectRef3;
            this.L$1 = objectRef4;
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef3;
            objectRef2 = objectRef4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) this.L$1;
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        SportShareDataBean sportShareDataBean = new SportShareDataBean();
        sportShareDataBean.setImageShareType(2);
        sportShareDataBean.setAvatar(hnh.l().t("user_avatar"));
        sportShareDataBean.setUserName(bm.a().i());
        sportShareDataBean.setSubInfoLeft((String) objectRef.element);
        sportShareDataBean.setSubInfoRight((String) objectRef2.element);
        u1.c().a("/sports/SportShareActivity").withParcelable("sportShareDataKey", sportShareDataBean).navigation();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementHistoryActivity$screenShotAndShare$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
