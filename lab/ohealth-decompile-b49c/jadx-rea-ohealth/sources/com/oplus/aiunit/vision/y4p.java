package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.d4e;
import com.oplus.aiunit.vision.n4p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nH\u0016¢\u0006\u0004\b \u0010\rJ\u001f\u0010!\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nH\u0016¢\u0006\u0004\b!\u0010\rR$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/y4p;", "Lcom/oplus/aiunit/vision/qc1;", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "<init>", "()V", "watchface", "", "k", "(Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;)V", "", "operateWfList", "c", "(Ljava/util/List;)V", "watchFace", CmcdData.STREAM_TYPE_LIVE, "(Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;)V", "", "wfUnique", "", "watchFaces", "Lcom/oplus/aiunit/vision/add;", "", "emitter", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/util/List;Lcom/oplus/aiunit/vision/add;)V", "Lcom/oplus/aiunit/vision/u51;", "currentDataManager", "uniqueId", "Lcom/oplus/aiunit/vision/ocd;", "g", "(Lcom/oplus/aiunit/vision/u51;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "b", "e", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "j", "()Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "setModel", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;)V", "model", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearOs4EventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n774#2:185\n865#2,2:186\n1563#2:188\n1634#2,3:189\n1869#2,2:192\n1869#2,2:194\n1878#2,3:196\n*S KotlinDebug\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper\n*L\n35#1:185\n35#1:186,2\n36#1:188\n36#1:189,3\n72#1:192,2\n85#1:194,2\n179#1:196,3\n*E\n"})
/* loaded from: classes2.dex */
public final class y4p extends qc1<FavoriteWatchFace, WatchFace> {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public WatchFacesModel model = n4p.a.l();

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/y4p$a", "Lcom/oplus/aiunit/vision/n4p$c;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4EventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$addAndSetActiveWatchFace$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1869#2,2:185\n*S KotlinDebug\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$addAndSetActiveWatchFace$1$1\n*L\n139#1:185,2\n*E\n"})
    public static final class a implements n4p.c {
        public final /* synthetic */ WatchFace a;
        public final /* synthetic */ y4p b;
        public final /* synthetic */ add<Boolean> c;

        public a(WatchFace watchFace, y4p y4pVar, add<Boolean> addVar) {
            this.a = watchFace;
            this.b = y4pVar;
            this.c = addVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.c
        public void a(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
            Intrinsics.checkNotNullParameter(favoriteWatchFaces, "favoriteWatchFaces");
            hnp.a("WearOs2EventHelper", "onFavoriteChanged favoriteWatchFaces " + favoriteWatchFaces);
            WatchFace watchFace = this.a;
            y4p y4pVar = this.b;
            add<Boolean> addVar = this.c;
            for (FavoriteWatchFace favoriteWatchFace : favoriteWatchFaces) {
                hnp.a("WearOs2EventHelper", "onFavoriteChanged it.packageName " + favoriteWatchFace.getPackageName());
                if (watchFace != null) {
                    d4e.Companion companion = d4e.INSTANCE;
                    if (TextUtils.equals(companion.c(favoriteWatchFace), companion.c(watchFace))) {
                        n4p.a.removeFavoriteListener(this);
                        WatchFacesModel model = y4pVar.getModel();
                        if (model != null) {
                            model.selectFavoriteWatchFace(favoriteWatchFace);
                        }
                        addVar.onNext(Boolean.TRUE);
                        addVar.onComplete();
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/y4p$b", "Lcom/oplus/aiunit/vision/n4p$b;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "watchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements n4p.b {
        public final /* synthetic */ String b;
        public final /* synthetic */ add<Boolean> c;

        public b(String str, add<Boolean> addVar) {
            this.b = str;
            this.c = addVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.b
        public void a(List<? extends WatchFace> watchFaces) {
            Intrinsics.checkNotNullParameter(watchFaces, "watchFaces");
            hnp.a("WearOs2EventHelper", "return onAvailableChanged ");
            y4p.this.i(this.b, watchFaces, this.c);
            n4p.a.removeAvailableListener(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/y4p$c", "Lcom/oplus/aiunit/vision/n4p$c;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4EventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$findTargetToFavorite$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1869#2,2:185\n*S KotlinDebug\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$findTargetToFavorite$1$1\n*L\n92#1:185,2\n*E\n"})
    public static final class c implements n4p.c {
        public final /* synthetic */ String a;
        public final /* synthetic */ y4p b;
        public final /* synthetic */ add<Boolean> c;

        public c(String str, y4p y4pVar, add<Boolean> addVar) {
            this.a = str;
            this.b = y4pVar;
            this.c = addVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.c
        public void a(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
            Intrinsics.checkNotNullParameter(favoriteWatchFaces, "favoriteWatchFaces");
            hnp.a("WearOs2EventHelper", "onFavoriteChanged favoriteWatchFaces " + favoriteWatchFaces);
            String str = this.a;
            y4p y4pVar = this.b;
            add<Boolean> addVar = this.c;
            for (FavoriteWatchFace favoriteWatchFace : favoriteWatchFaces) {
                hnp.a("WearOs2EventHelper", "onFavoriteChanged it.packageName " + favoriteWatchFace.getPackageName());
                if (TextUtils.equals(d4e.INSTANCE.c(favoriteWatchFace), str)) {
                    n4p.a.removeFavoriteListener(this);
                    WatchFacesModel model = y4pVar.getModel();
                    if (model != null) {
                        model.selectFavoriteWatchFace(favoriteWatchFace);
                    }
                    addVar.onNext(Boolean.TRUE);
                    addVar.onComplete();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/y4p$d", "Lcom/oplus/aiunit/vision/n4p$c;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearOs4EventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$onGetAddWatchFaces$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1869#2,2:185\n*S KotlinDebug\n*F\n+ 1 WearOs4EventHelper.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4EventHelper$onGetAddWatchFaces$1\n*L\n45#1:185,2\n*E\n"})
    public static final class d implements n4p.c {
        public final /* synthetic */ WatchFace a;
        public final /* synthetic */ List<Integer> b;
        public final /* synthetic */ y4p c;

        public d(WatchFace watchFace, List<Integer> list, y4p y4pVar) {
            this.a = watchFace;
            this.b = list;
            this.c = y4pVar;
        }

        @Override // com.oplus.aiunit.vision.n4p.c
        public void a(List<? extends FavoriteWatchFace> favoriteWatchFaces) {
            Intrinsics.checkNotNullParameter(favoriteWatchFaces, "favoriteWatchFaces");
            hnp.d("WearOs2EventHelper", "onFavoriteChanged favoriteWatchFaces " + favoriteWatchFaces);
            WatchFace watchFace = this.a;
            List<Integer> list = this.b;
            y4p y4pVar = this.c;
            for (FavoriteWatchFace favoriteWatchFace : favoriteWatchFaces) {
                d4e.Companion companion = d4e.INSTANCE;
                if (TextUtils.equals(companion.c(favoriteWatchFace), companion.c(watchFace)) || (!TextUtils.equals(companion.c(favoriteWatchFace), companion.c(watchFace)) && Intrinsics.areEqual(favoriteWatchFace.getPackageName(), watchFace.getPackageName()) && !list.contains(Integer.valueOf(favoriteWatchFace.getFavoriteId())))) {
                    hnp.d("WearOs2EventHelper", "selectFavoriteWatchFace it.packageName " + favoriteWatchFace.getPackageName());
                    n4p.a.removeFavoriteListener(this);
                    WatchFacesModel model = y4pVar.getModel();
                    if (model != null) {
                        model.selectFavoriteWatchFace(favoriteWatchFace);
                    }
                }
            }
        }
    }

    public static final void h(u51 u51Var, String str, y4p y4pVar, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        hnp.a("WearOs2EventHelper", "favorites " + u51Var.k());
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str);
        if (baseWatchFaceBeanB == null) {
            hnp.a("WearOs2EventHelper", "to addAvailableChangedListener ");
            n4p.a.addAvailableChangedListener(y4pVar.new b(str, emitter));
            return;
        }
        hnp.a("WearOs2EventHelper", "to onGetSetCurrentWatchFace ");
        if (baseWatchFaceBeanB.getCompanionWatchFace() instanceof FavoriteWatchFace) {
            WatchFace companionWatchFace = baseWatchFaceBeanB.getCompanionWatchFace();
            Intrinsics.checkNotNull(companionWatchFace, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace");
            y4pVar.l((FavoriteWatchFace) companionWatchFace);
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
            return;
        }
        hnp.g("WearOs2EventHelper", "companionWatchFace is not FavoriteWatchFace. ");
        WatchFace companionWatchFace2 = baseWatchFaceBeanB.getCompanionWatchFace();
        n4p.a.addFavoriteChangedListener(new a(companionWatchFace2, y4pVar, emitter));
        WatchFacesModel watchFacesModel = y4pVar.model;
        if (watchFacesModel != null) {
            Intrinsics.checkNotNull(companionWatchFace2);
            watchFacesModel.addFavoriteWatchFace(companionWatchFace2);
        }
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void b(@Nullable List<FavoriteWatchFace> operateWfList) {
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void c(@Nullable List<FavoriteWatchFace> operateWfList) {
        hnp.a("WearOs2EventHelper", "onGetDeleteWatchFaces operateWfList " + operateWfList);
        if (operateWfList != null) {
            for (FavoriteWatchFace favoriteWatchFace : operateWfList) {
                WatchFacesModel watchFacesModel = this.model;
                if (watchFacesModel != null) {
                    watchFacesModel.removeFavoriteWatchFace(favoriteWatchFace);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void e(@Nullable List<FavoriteWatchFace> operateWfList) {
        hnp.a("WearOs2EventHelper", "onSortWatchFaces operateWfList " + operateWfList);
        if (operateWfList != null) {
            int i = 0;
            for (Object obj : operateWfList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                FavoriteWatchFace favoriteWatchFace = (FavoriteWatchFace) obj;
                hnp.a("WearOs2EventHelper", "onSortWatchFaces index " + i + " : favoriteWatchFace " + favoriteWatchFace);
                WatchFacesModel watchFacesModel = this.model;
                if (watchFacesModel != null) {
                    watchFacesModel.moveFavoriteWatchFaceToPosition(favoriteWatchFace, i);
                }
                i = i2;
            }
        }
    }

    @NotNull
    public final ocd<Boolean> g(@NotNull final u51 currentDataManager, @NotNull final String uniqueId) {
        Intrinsics.checkNotNullParameter(currentDataManager, "currentDataManager");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ocd<Boolean> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.x4p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                y4p.h(currentDataManager, uniqueId, this, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    public final void i(@NotNull String wfUnique, @NotNull List<? extends WatchFace> watchFaces, @NotNull add<Boolean> emitter) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(watchFaces, "watchFaces");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        for (WatchFace watchFace : watchFaces) {
            hnp.a("WearOs2EventHelper", "onAvailableChangedListener it.packageName " + watchFace.getPackageName());
            if (TextUtils.equals(d4e.INSTANCE.c(watchFace), wfUnique)) {
                n4p.a.addFavoriteChangedListener(new c(wfUnique, this, emitter));
                WatchFacesModel watchFacesModel = this.model;
                if (watchFacesModel != null) {
                    watchFacesModel.addFavoriteWatchFace(watchFace);
                }
            }
        }
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final WatchFacesModel getModel() {
        return this.model;
    }

    @Override // com.oplus.aiunit.vision.qc1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void a(@NotNull WatchFace watchface) {
        Intrinsics.checkNotNullParameter(watchface, "watchface");
        hnp.d("WearOs2EventHelper", "onGetAddWatchFaces multiple is " + watchface.getSupportsMultipleFavoriteInstances() + " operateWfList " + watchface);
        u51 u51VarG = onp.l().g();
        if (u51VarG == null) {
            hnp.g("WearOs2EventHelper", "onGetAddWatchFaces failed currentDataManager == null");
            return;
        }
        List<BaseWatchFaceBean> listK = u51VarG.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getFavorites(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) obj;
            if ((baseWatchFaceBean.getCompanionWatchFace() instanceof FavoriteWatchFace) && Intrinsics.areEqual(baseWatchFaceBean.getCompanionWatchFace().getPackageName(), watchface.getPackageName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WatchFace companionWatchFace = ((BaseWatchFaceBean) it.next()).getCompanionWatchFace();
            Intrinsics.checkNotNull(companionWatchFace, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace");
            arrayList2.add(Integer.valueOf(((FavoriteWatchFace) companionWatchFace).getFavoriteId()));
        }
        hnp.d("WearOs2EventHelper", "onGetAddWatchFaces favoriteIds " + arrayList2);
        n4p.a.addFavoriteChangedListener(new d(watchface, arrayList2, this));
        WatchFacesModel watchFacesModel = this.model;
        if (watchFacesModel != null) {
            watchFacesModel.addFavoriteWatchFace(watchface);
        }
    }

    public void l(@NotNull FavoriteWatchFace watchFace) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        hnp.a("WearOs2EventHelper", "onGetSetCurrentWatchFace operateWfList " + watchFace + " ");
        WatchFacesModel watchFacesModel = this.model;
        if (watchFacesModel != null) {
            watchFacesModel.selectFavoriteWatchFace(watchFace);
        }
    }
}
