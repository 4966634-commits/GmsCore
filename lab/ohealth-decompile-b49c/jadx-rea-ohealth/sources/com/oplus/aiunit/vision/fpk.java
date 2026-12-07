package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.devicemanager.processor.CloudDeviceProcessor;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/fpk;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "Lcom/heytap/health/base/share/SportShareDataBean;", "dataBean", "Lkotlin/Function1;", "", "onShareDataBeanFresh", "e", "(Ljava/lang/String;Lcom/heytap/health/base/share/SportShareDataBean;Lkotlin/jvm/functions/Function1;)V", TypedValues.Custom.S_STRING, "Lcom/heytap/databaseengine/model/SportDataDetail;", "sportDataDetail", "c", "(Ljava/lang/String;Lcom/heytap/databaseengine/model/SportDataDetail;Lcom/heytap/health/base/share/SportShareDataBean;Lkotlin/jvm/functions/Function1;)V", "d", "(Ljava/lang/String;Lcom/heytap/health/base/share/SportShareDataBean;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class fpk {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/fpk$b", "Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", "", "result", "", "b", "(Ljava/lang/String;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CloudDeviceProcessor.a<String> {
        public final /* synthetic */ String b;
        public final /* synthetic */ SportShareDataBean c;
        public final /* synthetic */ Function1<SportShareDataBean, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, SportShareDataBean sportShareDataBean, Function1<? super SportShareDataBean, Unit> function1) {
            this.b = str;
            this.c = sportShareDataBean;
            this.d = function1;
        }

        @Override // com.heytap.health.devicemanager.processor.CloudDeviceProcessor.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (TextUtils.isEmpty(result)) {
                fpk.this.d(this.b, this.c);
            } else {
                this.c.setCardTitle(result);
            }
            Function1<SportShareDataBean, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(this.c);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ String j;
        public final /* synthetic */ SportShareDataBean k;
        public final /* synthetic */ Function1<SportShareDataBean, Unit> l;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, SportShareDataBean sportShareDataBean, Function1<? super SportShareDataBean, Unit> function1) {
            this.j = str;
            this.k = sportShareDataBean;
            this.l = function1;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.g("SportShareDeviceUtil", "errorCode = " + result.getErrorCode());
            f2b.c("SportShareDeviceUtil", " result " + result);
            List list = (List) result.getObj();
            if (bwa.a(list)) {
                fpk.this.d(this.j, this.k);
                Function1<SportShareDataBean, Unit> function1 = this.l;
                if (function1 != null) {
                    function1.invoke(this.k);
                    return;
                }
                return;
            }
            fpk fpkVar = fpk.this;
            String str = this.j;
            Intrinsics.checkNotNull(list);
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.SportDataDetail");
            fpkVar.c(str, (SportDataDetail) obj, this.k, this.l);
        }
    }

    public final void c(String string, SportDataDetail sportDataDetail, SportShareDataBean dataBean, Function1<? super SportShareDataBean, Unit> onShareDataBeanFresh) {
        CloudDeviceProcessor.c(sportDataDetail.getDeviceUniqueId(), sportDataDetail.getDeviceType(), new b(string, dataBean, onShareDataBeanFresh));
    }

    public final void d(String string, SportShareDataBean dataBean) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{dataBean.getCardTitleType()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dataBean.setCardTitle(str);
    }

    public final void e(@Nullable String title, @Nullable SportShareDataBean dataBean, @Nullable Function1<? super SportShareDataBean, Unit> onShareDataBeanFresh) {
        if (dataBean == null || !TextUtils.isEmpty(dataBean.getCardTitle())) {
            return;
        }
        if (title == null || title.length() == 0) {
            title = w0h.j(com.heytap.sports.R$string.sports_share_card_title_heytap);
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setStartTime(LocalDate.now().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setGroupUnitType(2);
        dataReadOption.setReadSportMode(-3);
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1001);
        dataReadOption.setSortOrder(1);
        dataReadOption.setSsoid(bm.a().getSsoid());
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).h0(oc0.b()).E(new c(title, dataBean, onShareDataBeanFresh)).c();
    }
}
