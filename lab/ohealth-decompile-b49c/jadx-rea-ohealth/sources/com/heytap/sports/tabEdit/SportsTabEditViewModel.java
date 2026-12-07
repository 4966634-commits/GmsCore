package com.heytap.sports.tabEdit;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.tabEdit.SportsTabEditAdapter;
import com.heytap.sports.tabEdit.SportsTabEditViewModel;
import com.heytap.sports.tabEdit.net.UserSportsConfigReq;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qfa;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.ymh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0017\u0010\rJ\u001f\u0010\u0019\u001a\u00020\t2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\t2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010\u0003J\r\u0010!\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001b¢\u0006\u0004\b$\u0010\u001eR\u0016\u0010'\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010#\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R8\u0010.\u001a&\u0012\f\u0012\n +*\u0004\u0018\u00010\u00040\u0004 +*\u0012\u0012\f\u0012\n +*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00105\u001a\n +*\u0004\u0018\u00010\u000e0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u000f068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f068\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;¨\u0006B"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "tabKey", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b$b;", "D", "(I)Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b$b;", "", "Q", "", "H", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", UserInfo.SEX_OTHER, "(Ljava/lang/String;)Ljava/util/List;", "z", "fromPosition", "toPosition", "M", "(II)V", "P", "list", "K", "(Ljava/util/List;)V", "", "isHome", UserInfo.SEX_FEMALE, "(Z)V", "R", "I", "N", "()Z", "containsKeepTab", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "isDeviceSupportedCoach", "j", "isDeviceSupportedRecommend", "k", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "tabList", CmcdData.OBJECT_TYPE_MANIFEST, "sportTabList", "n", "Ljava/lang/String;", "spKey", "o", "cacheItems", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "C", "()Landroidx/lifecycle/MutableLiveData;", "cardsLiveData", "q", ExifInterface.LONGITUDE_EAST, "tabListLiveData", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsTabEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsTabEditViewModel.kt\ncom/heytap/sports/tabEdit/SportsTabEditViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n1563#2:380\n1634#2,3:381\n1869#2,2:384\n1563#2:386\n1634#2,3:387\n774#2:390\n865#2,2:391\n1869#2,2:393\n774#2:395\n865#2,2:396\n1617#2,9:398\n1869#2:407\n1870#2:409\n1626#2:410\n1617#2,9:411\n1869#2:420\n1870#2:422\n1626#2:423\n1#3:408\n1#3:421\n*S KotlinDebug\n*F\n+ 1 SportsTabEditViewModel.kt\ncom/heytap/sports/tabEdit/SportsTabEditViewModel\n*L\n281#1:380\n281#1:381,3\n283#1:384,2\n287#1:386\n287#1:387,3\n289#1:390\n289#1:391,2\n289#1:393,2\n307#1:395\n307#1:396,2\n320#1:398,9\n320#1:407\n320#1:409\n320#1:410\n346#1:411,9\n346#1:420\n346#1:422\n346#1:423\n320#1:408\n346#1:421\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsTabEditViewModel extends ViewModel {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isDeviceSupportedCoach;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isDeviceSupportedRecommend;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean containsKeepTab = true;

    /* renamed from: l, reason: from kotlin metadata */
    public final List<Integer> tabList = Collections.synchronizedList(new ArrayList());

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public List<Integer> sportTabList = new ArrayList();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String spKey;

    /* renamed from: o, reason: from kotlin metadata */
    public String cacheItems;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<SportsTabEditAdapter.b>> cardsLiveData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Integer>> tabListLiveData;

    public SportsTabEditViewModel() {
        String str = ymh.a + bm.a().getSsoid();
        this.spKey = str;
        this.cacheItems = hnh.m("health_common_sp_name").t(str);
        this.cardsLiveData = new MutableLiveData<>();
        this.tabListLiveData = new MutableLiveData<>();
    }

    public static final CharSequence A(int i) {
        return String.valueOf(i);
    }

    public static final CharSequence B(Integer num) {
        return String.valueOf(num);
    }

    public static /* synthetic */ void G(SportsTabEditViewModel sportsTabEditViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sportsTabEditViewModel.F(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void L(SportsTabEditViewModel sportsTabEditViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        sportsTabEditViewModel.K(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SportsTabEditAdapter.b.d());
        arrayList.add(new SportsTabEditAdapter.b.a(0));
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = this.sportTabList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (!d3l.e().contains(Integer.valueOf(iIntValue))) {
                arrayList2.add(Integer.valueOf(iIntValue));
            } else if (iIntValue == -1) {
                arrayList.add(new SportsTabEditAdapter.b.a(1));
            } else {
                arrayList.add(D(iIntValue));
            }
        }
        this.sportTabList.removeAll(arrayList2);
        z();
        this.cardsLiveData.postValue(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(SportsTabEditViewModel sportsTabEditViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        sportsTabEditViewModel.R(list);
    }

    @NotNull
    public final MutableLiveData<List<SportsTabEditAdapter.b>> C() {
        return this.cardsLiveData;
    }

    public final SportsTabEditAdapter.b.C0494b D(int tabKey) {
        f2b.c("SportsEntranceViewModel", "getSportsTabCard: get sport " + tabKey + "'s tab");
        SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(tabKey));
        Integer sportName = sportsTabEnumC != null ? sportsTabEnumC.getSportName() : null;
        Intrinsics.checkNotNull(sportName);
        int iIntValue = sportName.intValue();
        Integer sportIcon = sportsTabEnumC.getSportIcon();
        Intrinsics.checkNotNull(sportIcon);
        return new SportsTabEditAdapter.b.C0494b(iIntValue, sportIcon.intValue());
    }

    @NotNull
    public final MutableLiveData<List<Integer>> E() {
        return this.tabListLiveData;
    }

    public final void F(boolean isHome) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SportsTabEditViewModel$initTabItems$1(this, isHome, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(Continuation<? super List<Integer>> continuation) {
        SportsTabEditViewModel$queryUserTabConfig$1 sportsTabEditViewModel$queryUserTabConfig$1;
        List<UserSportsConfigReq.CardInfo> list;
        if (continuation instanceof SportsTabEditViewModel$queryUserTabConfig$1) {
            sportsTabEditViewModel$queryUserTabConfig$1 = (SportsTabEditViewModel$queryUserTabConfig$1) continuation;
            int i = sportsTabEditViewModel$queryUserTabConfig$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportsTabEditViewModel$queryUserTabConfig$1.label = i - Integer.MIN_VALUE;
            } else {
                sportsTabEditViewModel$queryUserTabConfig$1 = new SportsTabEditViewModel$queryUserTabConfig$1(this, continuation);
            }
        }
        Object objJ = sportsTabEditViewModel$queryUserTabConfig$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportsTabEditViewModel$queryUserTabConfig$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objJ);
                f2b.c("SportsEntranceViewModel", "queryUserTabConfig started");
                qfa qfaVarA = rfa.a();
                sportsTabEditViewModel$queryUserTabConfig$1.label = 1;
                objJ = qfaVarA.j(sportsTabEditViewModel$queryUserTabConfig$1);
                if (objJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objJ);
            }
            UserSportsConfigReq.QueryResult queryResult = (UserSportsConfigReq.QueryResult) ((BaseResponse) objJ).getBody();
            List<UserSportsConfigReq.CardInfo> listB = queryResult != null ? queryResult.b() : null;
            List<UserSportsConfigReq.CardInfo> listA = queryResult != null ? queryResult.a() : null;
            f2b.c("SportsEntranceViewModel", "user's tab config is " + listB + ", hideCardInfoList is " + listA);
            List<UserSportsConfigReq.CardInfo> list2 = listB;
            if ((list2 == null || list2.isEmpty()) && ((list = listA) == null || list.isEmpty())) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            if (listB != null) {
                List<UserSportsConfigReq.CardInfo> list3 = listB;
                ArrayList<Integer> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    SportsTabEnum sportsTabEnumD = d3l.d(((UserSportsConfigReq.CardInfo) it.next()).getCardCode());
                    arrayList2.add(sportsTabEnumD != null ? Boxing.boxInt(sportsTabEnumD.getFragmentTabKey()) : null);
                }
                for (Integer num : arrayList2) {
                    if (num != null) {
                        arrayList.add(num);
                    }
                }
            }
            arrayList.add(Boxing.boxInt(-1));
            if (listA != null) {
                List<UserSportsConfigReq.CardInfo> list4 = listA;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    SportsTabEnum sportsTabEnumD2 = d3l.d(((UserSportsConfigReq.CardInfo) it2.next()).getCardCode());
                    arrayList3.add(sportsTabEnumD2 != null ? Boxing.boxInt(sportsTabEnumD2.getFragmentTabKey()) : null);
                }
                ArrayList<Integer> arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (!CollectionsKt.contains(arrayList, (Integer) obj)) {
                        arrayList4.add(obj);
                    }
                }
                for (Integer num2 : arrayList4) {
                    if (num2 != null) {
                        arrayList.add(num2);
                    }
                }
            }
            if (!arrayList.contains(Boxing.boxInt(16))) {
                arrayList.add(0, Boxing.boxInt(16));
            }
            if (d3l.e().size() > arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return d3l.e();
                }
                List<Integer> listE = d3l.e();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : listE) {
                    if (!arrayList.contains(Boxing.boxInt(((Number) obj2).intValue()))) {
                        arrayList5.add(obj2);
                    }
                }
                Boxing.boxBoolean(arrayList.addAll(arrayList5));
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public final void I() {
        Integer num;
        SportsTabEnum sportsTabEnumC;
        Integer sportName;
        int iIndexOf = this.sportTabList.indexOf(-1);
        String cacheItems = this.cacheItems;
        Intrinsics.checkNotNullExpressionValue(cacheItems, "cacheItems");
        List<Integer> listO = O(cacheItems);
        if (this.sportTabList.isEmpty() || listO.isEmpty()) {
            return;
        }
        int size = this.sportTabList.size();
        int i = 0;
        while (i < size) {
            Pair pair = i < iIndexOf ? new Pair(1, Integer.valueOf(i + 1)) : new Pair(2, null);
            int iIntValue = ((Number) pair.component1()).intValue();
            Integer num2 = (Integer) pair.component2();
            int iIntValue2 = this.sportTabList.get(i).intValue();
            if ((i <= iIndexOf || listO.indexOf(Integer.valueOf(iIntValue2)) <= listO.indexOf(-1)) && (((num = (Integer) CollectionsKt.getOrNull(listO, i)) == null || iIntValue2 != num.intValue()) && (sportsTabEnumC = d3l.c(Integer.valueOf(iIntValue2))) != null && (sportName = sportsTabEnumC.getSportName()) != null)) {
                pqc.a().a("moduleid", Integer.valueOf(iIntValue)).a("position1", num2).a("sport_card_name", w0h.d().getString(sportName.intValue())).b();
            }
            i++;
        }
    }

    public final void K(@Nullable List<Integer> list) {
        hnh hnhVarM = hnh.m("health_common_sp_name");
        String str = this.spKey;
        if (list == null) {
            list = this.sportTabList;
        }
        hnhVarM.B(str, CollectionsKt.joinToString$default(list, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
        f2b.c("SportsEntranceViewModel", "saveTabConfigToCache: tab config has been saved to cache!");
    }

    public final void M(int fromPosition, int toPosition) {
        Collections.swap(this.sportTabList, fromPosition - 2, toPosition - 2);
    }

    public final boolean N() {
        List<Integer> list = this.sportTabList;
        String cacheItems = this.cacheItems;
        Intrinsics.checkNotNullExpressionValue(cacheItems, "cacheItems");
        return Intrinsics.areEqual(list, O(cacheItems));
    }

    public final List<Integer> O(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(@NotNull Continuation<? super Unit> continuation) {
        SportsTabEditViewModel$updateCache$1 sportsTabEditViewModel$updateCache$1;
        if (continuation instanceof SportsTabEditViewModel$updateCache$1) {
            sportsTabEditViewModel$updateCache$1 = (SportsTabEditViewModel$updateCache$1) continuation;
            int i = sportsTabEditViewModel$updateCache$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportsTabEditViewModel$updateCache$1.label = i - Integer.MIN_VALUE;
            } else {
                sportsTabEditViewModel$updateCache$1 = new SportsTabEditViewModel$updateCache$1(this, continuation);
            }
        }
        Object obj = sportsTabEditViewModel$updateCache$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportsTabEditViewModel$updateCache$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContextB = fw8.a.b("SportsTabVM");
            SportsTabEditViewModel$updateCache$2 sportsTabEditViewModel$updateCache$2 = new SportsTabEditViewModel$updateCache$2(this, null);
            sportsTabEditViewModel$updateCache$1.label = 1;
            if (BuildersKt.withContext(coroutineContextB, sportsTabEditViewModel$updateCache$2, sportsTabEditViewModel$updateCache$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z();
        return Unit.INSTANCE;
    }

    public final void R(@Nullable List<Integer> list) {
        if (list == null) {
            list = this.sportTabList;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SportsTabEditViewModel$uploadUserTabConfig$1(list, null), 3, null);
    }

    public final void y(boolean containsKeepTab) {
        this.containsKeepTab = containsKeepTab;
        z();
    }

    public final void z() {
        SportsTabEnum sportsTabEnumC;
        f2b.c("SportsEntranceViewModel", "initTabAndViewpager: tab config cache is " + this.cacheItems);
        List<Integer> listMutableListOf = CollectionsKt.mutableListOf(0);
        if (this.isDeviceSupportedCoach) {
            listMutableListOf.add(14);
        }
        String cacheItems = this.cacheItems;
        Intrinsics.checkNotNullExpressionValue(cacheItems, "cacheItems");
        List listSplit$default = StringsKt.split$default((CharSequence) cacheItems, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        List arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList = CollectionsKt.take(arrayList, RangesKt.coerceAtLeast(arrayList.indexOf(-1), 0));
        }
        f2b.c("SportsEntranceViewModel", "initTabAndViewpager: displayed tabs in cache are " + arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            if (d3l.e().contains(Integer.valueOf(iIntValue)) && (sportsTabEnumC = d3l.c(Integer.valueOf(iIntValue))) != null) {
                int fragmentTabKey = sportsTabEnumC.getFragmentTabKey();
                if (this.containsKeepTab || fragmentTabKey != 3) {
                    if (this.isDeviceSupportedRecommend || fragmentTabKey != 16) {
                        listMutableListOf.add(Integer.valueOf(fragmentTabKey));
                    }
                }
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(listMutableListOf, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.e3l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsTabEditViewModel.A(((Integer) obj).intValue());
            }
        }, 31, null);
        List<Integer> tabList = this.tabList;
        Intrinsics.checkNotNullExpressionValue(tabList, "tabList");
        if (Intrinsics.areEqual(strJoinToString$default, CollectionsKt.joinToString$default(tabList, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.f3l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsTabEditViewModel.B((Integer) obj);
            }
        }, 31, null))) {
            return;
        }
        this.tabList.clear();
        this.tabList.addAll(listMutableListOf);
        this.tabListLiveData.postValue(listMutableListOf);
    }
}
