package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.gymstrengthtraining.StrengthTrainingActionPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ?2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0006!@AB\u001cCB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J+\u0010'\u001a\u00020\u00112\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b2\u00103J\u0013\u00105\u001a\u000204*\u00020\bH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/pfm;", "Lcom/oplus/aiunit/vision/v2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "startTimestamp", "", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "k0", "(J)Ljava/util/List;", "uploadedList", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "", "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "c0", "()J", "dataList", "m0", "(Ljava/util/List;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/rhl;", "d0", "()Lcom/oplus/aiunit/vision/rhl;", "pojoList", "j0", "(Ljava/util/List;Ljava/util/List;)V", "uploadDataList", "Lcom/oplus/aiunit/vision/pfm$d;", "b0", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/pfm$d;", "o0", "(Ljava/util/List;)Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "oldData", "newData", "", "l0", "(Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;)Z", "", "n0", "(J)I", "data", "Lcom/oplus/aiunit/vision/pfm$c;", "a0", "(Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;)Lcom/oplus/aiunit/vision/pfm$c;", "Lcom/oplus/aiunit/vision/chl;", "o", "Lcom/oplus/aiunit/vision/chl;", "dao", TtmlNode.TAG_P, "f", "e", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncStrengthTrainingAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStrengthTrainingAction.kt\ncom/heytap/databaseengineservice/sync/syncdata/gymstrengthtraining/SyncStrengthTrainingAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,379:1\n1869#2,2:380\n1869#2:382\n1870#2:390\n1869#2,2:391\n1563#2:394\n1634#2,3:395\n1869#2,2:398\n1869#2,2:400\n1869#2,2:402\n1869#2,2:404\n1869#2:406\n1869#2,2:407\n1870#2:409\n1563#2:410\n1634#2,3:411\n382#3,7:383\n1#4:393\n*S KotlinDebug\n*F\n+ 1 SyncStrengthTrainingAction.kt\ncom/heytap/databaseengineservice/sync/syncdata/gymstrengthtraining/SyncStrengthTrainingAction\n*L\n71#1:380,2\n129#1:382\n129#1:390\n137#1:391,2\n191#1:394\n191#1:395,3\n220#1:398,2\n230#1:400,2\n272#1:402,2\n278#1:404,2\n283#1:406\n285#1:407,2\n283#1:409\n49#1:410\n49#1:411,3\n131#1:383,7\n*E\n"})
/* loaded from: classes8.dex */
public final class pfm extends v2m<ResponseVersionsData<StrengthTrainingActionPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final chl dao;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/pfm$b;", "", "", "dataClient", "", "workoutStartTime", "<init>", "(Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDataClient", "b", "J", "getWorkoutStartTime", "()J", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pfm$b, reason: from toString */
    public static final /* data */ class GroupKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dataClient;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long workoutStartTime;

        public GroupKey(@NotNull String dataClient, long j) {
            Intrinsics.checkNotNullParameter(dataClient, "dataClient");
            this.dataClient = dataClient;
            this.workoutStartTime = j;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupKey)) {
                return false;
            }
            GroupKey groupKey = (GroupKey) other;
            return Intrinsics.areEqual(this.dataClient, groupKey.dataClient) && this.workoutStartTime == groupKey.workoutStartTime;
        }

        public int hashCode() {
            return (this.dataClient.hashCode() * 31) + Long.hashCode(this.workoutStartTime);
        }

        @NotNull
        public String toString() {
            return "GroupKey(dataClient=" + this.dataClient + ", workoutStartTime=" + this.workoutStartTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0010R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/pfm$c;", "", "", "dataClient", "", "workoutStartTime", "", "workoutType", "actionIndex", "actionId", "setIndex", "<init>", "(Ljava/lang/String;JIIII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDataClient", "b", "J", "getWorkoutStartTime", "()J", "c", "I", "getWorkoutType", "d", "getActionIndex", "e", "getActionId", "f", "getSetIndex", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pfm$c, reason: from toString */
    public static final /* data */ class PrimaryKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dataClient;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long workoutStartTime;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int workoutType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int actionIndex;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int actionId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int setIndex;

        public PrimaryKey(@NotNull String dataClient, long j, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dataClient, "dataClient");
            this.dataClient = dataClient;
            this.workoutStartTime = j;
            this.workoutType = i;
            this.actionIndex = i2;
            this.actionId = i3;
            this.setIndex = i4;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryKey)) {
                return false;
            }
            PrimaryKey primaryKey = (PrimaryKey) other;
            return Intrinsics.areEqual(this.dataClient, primaryKey.dataClient) && this.workoutStartTime == primaryKey.workoutStartTime && this.workoutType == primaryKey.workoutType && this.actionIndex == primaryKey.actionIndex && this.actionId == primaryKey.actionId && this.setIndex == primaryKey.setIndex;
        }

        public int hashCode() {
            return (((((((((this.dataClient.hashCode() * 31) + Long.hashCode(this.workoutStartTime)) * 31) + Integer.hashCode(this.workoutType)) * 31) + Integer.hashCode(this.actionIndex)) * 31) + Integer.hashCode(this.actionId)) * 31) + Integer.hashCode(this.setIndex);
        }

        @NotNull
        public String toString() {
            return "PrimaryKey(dataClient=" + this.dataClient + ", workoutStartTime=" + this.workoutStartTime + ", workoutType=" + this.workoutType + ", actionIndex=" + this.actionIndex + ", actionId=" + this.actionId + ", setIndex=" + this.setIndex + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/pfm$d;", "", "", "Lcom/oplus/aiunit/vision/pfm$e;", "chunks", "", "groupCount", "skippedGroupCount", "maxDetailsSize", "<init>", "(Ljava/util/List;III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "c", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pfm$d, reason: from toString */
    public static final /* data */ class UploadBuildResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UploadChunk> chunks;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int groupCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int skippedGroupCount;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int maxDetailsSize;

        public UploadBuildResult(@NotNull List<UploadChunk> chunks, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(chunks, "chunks");
            this.chunks = chunks;
            this.groupCount = i;
            this.skippedGroupCount = i2;
            this.maxDetailsSize = i3;
        }

        @NotNull
        public final List<UploadChunk> a() {
            return this.chunks;
        }

        /* renamed from: b, reason: from getter */
        public final int getGroupCount() {
            return this.groupCount;
        }

        /* renamed from: c, reason: from getter */
        public final int getMaxDetailsSize() {
            return this.maxDetailsSize;
        }

        /* renamed from: d, reason: from getter */
        public final int getSkippedGroupCount() {
            return this.skippedGroupCount;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadBuildResult)) {
                return false;
            }
            UploadBuildResult uploadBuildResult = (UploadBuildResult) other;
            return Intrinsics.areEqual(this.chunks, uploadBuildResult.chunks) && this.groupCount == uploadBuildResult.groupCount && this.skippedGroupCount == uploadBuildResult.skippedGroupCount && this.maxDetailsSize == uploadBuildResult.maxDetailsSize;
        }

        public int hashCode() {
            return (((((this.chunks.hashCode() * 31) + Integer.hashCode(this.groupCount)) * 31) + Integer.hashCode(this.skippedGroupCount)) * 31) + Integer.hashCode(this.maxDetailsSize);
        }

        @NotNull
        public String toString() {
            return "UploadBuildResult(chunks=" + this.chunks + ", groupCount=" + this.groupCount + ", skippedGroupCount=" + this.skippedGroupCount + ", maxDetailsSize=" + this.maxDetailsSize + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/pfm$e;", "", "", "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "pojoList", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "uploadedList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pfm$e, reason: from toString */
    public static final /* data */ class UploadChunk {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StrengthTrainingActionPOJO> pojoList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DBStrengthTrainingAction> uploadedList;

        public UploadChunk(@NotNull List<StrengthTrainingActionPOJO> pojoList, @NotNull List<DBStrengthTrainingAction> uploadedList) {
            Intrinsics.checkNotNullParameter(pojoList, "pojoList");
            Intrinsics.checkNotNullParameter(uploadedList, "uploadedList");
            this.pojoList = pojoList;
            this.uploadedList = uploadedList;
        }

        @NotNull
        public final List<StrengthTrainingActionPOJO> a() {
            return this.pojoList;
        }

        @NotNull
        public final List<DBStrengthTrainingAction> b() {
            return this.uploadedList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadChunk)) {
                return false;
            }
            UploadChunk uploadChunk = (UploadChunk) other;
            return Intrinsics.areEqual(this.pojoList, uploadChunk.pojoList) && Intrinsics.areEqual(this.uploadedList, uploadChunk.uploadedList);
        }

        public int hashCode() {
            return (this.pojoList.hashCode() * 31) + this.uploadedList.hashCode();
        }

        @NotNull
        public String toString() {
            return "UploadChunk(pojoList=" + this.pojoList + ", uploadedList=" + this.uploadedList + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/pfm$f;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "pojo", "", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "dbList", "<init>", "(Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "b", "()Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "Ljava/util/List;", "()Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pfm$f, reason: from toString */
    public static final /* data */ class UploadGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final StrengthTrainingActionPOJO pojo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DBStrengthTrainingAction> dbList;

        public UploadGroup(@NotNull StrengthTrainingActionPOJO pojo, @NotNull List<DBStrengthTrainingAction> dbList) {
            Intrinsics.checkNotNullParameter(pojo, "pojo");
            Intrinsics.checkNotNullParameter(dbList, "dbList");
            this.pojo = pojo;
            this.dbList = dbList;
        }

        @NotNull
        public final List<DBStrengthTrainingAction> a() {
            return this.dbList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final StrengthTrainingActionPOJO getPojo() {
            return this.pojo;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadGroup)) {
                return false;
            }
            UploadGroup uploadGroup = (UploadGroup) other;
            return Intrinsics.areEqual(this.pojo, uploadGroup.pojo) && Intrinsics.areEqual(this.dbList, uploadGroup.dbList);
        }

        public int hashCode() {
            return (this.pojo.hashCode() * 31) + this.dbList.hashCode();
        }

        @NotNull
        public String toString() {
            return "UploadGroup(pojo=" + this.pojo + ", dbList=" + this.dbList + ")";
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/pfm$g", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBStrengthTrainingAction> j;

        public g(List<DBStrengthTrainingAction> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncStrengthTrainingAction", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncStrengthTrainingAction", "pushData success: " + result.getModifiedTime());
            pfm.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        chl chlVarT0 = this.d.T0();
        Intrinsics.checkNotNullExpressionValue(chlVarT0, "strengthTrainingActionDao(...)");
        this.dao = chlVarT0;
    }

    private final long c0() {
        chl chlVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(chlVar.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(List<DBStrengthTrainingAction> uploadedList, PushSportHealthDataRspBody body) {
        if (uploadedList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap(uploadedList.size());
        LinkedHashSet linkedHashSet = new LinkedHashSet(uploadedList.size());
        for (DBStrengthTrainingAction dBStrengthTrainingAction : uploadedList) {
            map.put(a0(dBStrengthTrainingAction), dBStrengthTrainingAction);
            linkedHashSet.add(Long.valueOf(dBStrengthTrainingAction.getWorkoutStartTime()));
        }
        chl chlVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBStrengthTrainingAction> listJ = chlVar.j(ssoid, CollectionsKt.toList(linkedHashSet));
        ArrayList arrayList = new ArrayList(uploadedList.size());
        for (DBStrengthTrainingAction dBStrengthTrainingAction2 : listJ) {
            DBStrengthTrainingAction dBStrengthTrainingAction3 = (DBStrengthTrainingAction) map.get(a0(dBStrengthTrainingAction2));
            if (dBStrengthTrainingAction3 != null) {
                if (l0(dBStrengthTrainingAction2, dBStrengthTrainingAction3)) {
                    dBStrengthTrainingAction2.setSyncStatus(1);
                }
                dBStrengthTrainingAction2.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBStrengthTrainingAction2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.dao.b(arrayList);
    }

    public static final ocd f0(pfm pfmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return pfmVar.d0().a(pfmVar.getVirtualSsoid(), pfmVar.getEncryptedFriendSsoid(), it);
    }

    public static final ocd g0(pfm pfmVar, long j, long j2) {
        return pfmVar.d0().c(pfmVar.getVirtualSsoid(), pfmVar.getEncryptedFriendSsoid(), new PullDataVersionsParams(j, j2));
    }

    public static final Unit h0(pfm pfmVar, ResponseVersionsData response) {
        Intrinsics.checkNotNullParameter(response, "response");
        pfmVar.m0(response.getDataList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(ResponseVersionsData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List dataList = it.getDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dataList, 10));
        Iterator it2 = dataList.iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((StrengthTrainingActionPOJO) it2.next()).getModifiedTimestamp()));
        }
        return arrayList;
    }

    private final List<DBStrengthTrainingAction> k0(long startTimestamp) {
        chl chlVar = this.dao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return chlVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
    }

    private final void m0(List<StrengthTrainingActionPOJO> dataList) {
        if (dataList.isEmpty()) {
            wm4.c("SyncStrengthTrainingAction", "saveDownload dataList is empty");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(dataList.size());
        List<StrengthTrainingActionPOJO> list = dataList;
        int size = 0;
        for (StrengthTrainingActionPOJO strengthTrainingActionPOJO : list) {
            linkedHashSet.add(Long.valueOf(strengthTrainingActionPOJO.getStartTimestamp()));
            List<StrengthTrainingActionPOJO.DataListBean> details = strengthTrainingActionPOJO.getDetails();
            size += details != null ? details.size() : 0;
        }
        wm4.c("SyncStrengthTrainingAction", "saveDownloadData pojos=" + dataList.size() + ", details=" + size);
        HashMap map = new HashMap();
        chl chlVar = this.dao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        for (DBStrengthTrainingAction dBStrengthTrainingAction : chlVar.j(ssoid, CollectionsKt.toList(linkedHashSet))) {
            map.put(a0(dBStrengthTrainingAction), dBStrengthTrainingAction);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StrengthTrainingActionPOJO strengthTrainingActionPOJO2 = (StrengthTrainingActionPOJO) it.next();
            String dataClient = strengthTrainingActionPOJO2.getDataClient();
            List<StrengthTrainingActionPOJO.DataListBean> details2 = strengthTrainingActionPOJO2.getDetails();
            if (details2 == null) {
                details2 = CollectionsKt.emptyList();
            }
            for (StrengthTrainingActionPOJO.DataListBean dataListBean : details2) {
                String ssoid2 = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid2, "ssoid");
                Iterator it2 = it;
                StrengthTrainingActionPOJO strengthTrainingActionPOJO3 = strengthTrainingActionPOJO2;
                DBStrengthTrainingAction dBStrengthTrainingAction2 = new DBStrengthTrainingAction(ssoid2, dataClient, strengthTrainingActionPOJO2.getStartTimestamp(), dataListBean.getWorkoutType(), dataListBean.getActionIndex(), dataListBean.getActionId(), dataListBean.getSetIndex(), dataListBean.getValueUnitType(), n0(dataListBean.getValue()), dataListBean.getWeightType(), dataListBean.getWeightValue(), n0(dataListBean.getDuration()), n0(dataListBean.getRestDuration()), dataListBean.getDisplay(), dataListBean.getBreakthroughType(), 1, strengthTrainingActionPOJO3.getModifiedTimestamp());
                DBStrengthTrainingAction dBStrengthTrainingAction3 = (DBStrengthTrainingAction) map.get(a0(dBStrengthTrainingAction2));
                if (dBStrengthTrainingAction3 == null || dBStrengthTrainingAction3.getSyncStatus() != 0 || l0(dBStrengthTrainingAction3, dBStrengthTrainingAction2)) {
                    arrayList.add(dBStrengthTrainingAction2);
                } else {
                    dBStrengthTrainingAction3.setModifiedTimestamp(dBStrengthTrainingAction2.getModifiedTimestamp());
                    arrayList.add(dBStrengthTrainingAction3);
                }
                it = it2;
                strengthTrainingActionPOJO2 = strengthTrainingActionPOJO3;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.dao.a(arrayList);
    }

    public final PrimaryKey a0(DBStrengthTrainingAction data) {
        return new PrimaryKey(data.getDataClient(), data.getWorkoutStartTime(), data.getWorkoutType(), data.getActionIndex(), data.getActionId(), data.getSetIndex());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncStrengthTrainingAction", "pullDataByVersion begin!");
        SyncData.M(this, c0(), new Function1() { // from class: com.oplus.aiunit.vision.lfm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pfm.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.mfm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return pfm.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nfm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pfm.h0(this.i, (ResponseVersionsData) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ofm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pfm.i0((ResponseVersionsData) obj);
            }
        }, false, 32, null);
    }

    public final UploadBuildResult b0(List<DBStrengthTrainingAction> uploadDataList) {
        int i = 0;
        if (uploadDataList.isEmpty()) {
            return new UploadBuildResult(CollectionsKt.emptyList(), 0, 0, 0);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DBStrengthTrainingAction dBStrengthTrainingAction : uploadDataList) {
            GroupKey groupKey = new GroupKey(dBStrengthTrainingAction.getDataClient(), dBStrengthTrainingAction.getWorkoutStartTime());
            Object arrayList = linkedHashMap.get(groupKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(groupKey, arrayList);
            }
            ((List) arrayList).add(dBStrengthTrainingAction);
        }
        ArrayList arrayList2 = new ArrayList();
        Collection<List<DBStrengthTrainingAction>> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int size = 0;
        int i2 = 0;
        for (List<DBStrengthTrainingAction> list : collectionValues) {
            if (list.size() > size) {
                size = list.size();
            }
            if (list.size() > 99) {
                i2++;
                wm4.b("SyncStrengthTrainingAction", "upload group over limit, workoutStartTime=" + list.get(0).getWorkoutStartTime() + ", dataClient=" + list.get(0).getDataClient() + ", detailsSize=" + list.size() + ", limit=99");
            } else {
                Intrinsics.checkNotNull(list);
                arrayList2.add(new UploadGroup(o0(list), list));
            }
        }
        if (arrayList2.isEmpty()) {
            return new UploadBuildResult(CollectionsKt.emptyList(), linkedHashMap.size(), i2, size);
        }
        ArrayList arrayList3 = new ArrayList();
        while (i < arrayList2.size()) {
            int iCoerceAtMost = RangesKt.coerceAtMost(i + 10, arrayList2.size());
            ArrayList arrayList4 = new ArrayList(iCoerceAtMost - i);
            ArrayList arrayList5 = new ArrayList();
            while (i < iCoerceAtMost) {
                Object obj = arrayList2.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                UploadGroup uploadGroup = (UploadGroup) obj;
                arrayList4.add(uploadGroup.getPojo());
                arrayList5.addAll(uploadGroup.a());
                i++;
            }
            arrayList3.add(new UploadChunk(arrayList4, arrayList5));
            i = iCoerceAtMost;
        }
        return new UploadBuildResult(arrayList3, linkedHashMap.size(), i2, size);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
    }

    public final rhl d0() {
        Object objB = k3h.b(rhl.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (rhl) objB;
    }

    public final void j0(List<StrengthTrainingActionPOJO> pojoList, List<DBStrengthTrainingAction> uploadedList) {
        d0().b(pojoList).D0(s2m.INSTANCE.a()).f(new g(uploadedList));
    }

    public final boolean l0(DBStrengthTrainingAction oldData, DBStrengthTrainingAction newData) {
        return newData != null && Intrinsics.areEqual(newData.getDataClient(), oldData.getDataClient()) && newData.getWorkoutStartTime() == oldData.getWorkoutStartTime() && newData.getWorkoutType() == oldData.getWorkoutType() && newData.getActionIndex() == oldData.getActionIndex() && newData.getActionId() == oldData.getActionId() && newData.getSetIndex() == oldData.getSetIndex() && newData.getValueUnitType() == oldData.getValueUnitType() && newData.getValue() == oldData.getValue() && newData.getWeightType() == oldData.getWeightType() && newData.getWeightValue() == oldData.getWeightValue() && newData.getDuration() == oldData.getDuration() && newData.getRestDuration() == oldData.getRestDuration() && newData.getDisplay() == oldData.getDisplay() && newData.getBreakthroughType() == oldData.getBreakthroughType();
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "STRENGTH_TRAINING_ACTION";
    }

    public final int n0(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public final StrengthTrainingActionPOJO o0(List<DBStrengthTrainingAction> list) {
        DBStrengthTrainingAction dBStrengthTrainingAction = list.get(0);
        StrengthTrainingActionPOJO strengthTrainingActionPOJO = new StrengthTrainingActionPOJO();
        strengthTrainingActionPOJO.setDataClient(dBStrengthTrainingAction.getDataClient());
        strengthTrainingActionPOJO.setStartTimestamp(dBStrengthTrainingAction.getWorkoutStartTime());
        List<DBStrengthTrainingAction> list2 = list;
        Iterator<T> it = list2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Long lValueOf = Long.valueOf(((DBStrengthTrainingAction) it.next()).getModifiedTimestamp());
        while (it.hasNext()) {
            Long lValueOf2 = Long.valueOf(((DBStrengthTrainingAction) it.next()).getModifiedTimestamp());
            if (lValueOf.compareTo(lValueOf2) < 0) {
                lValueOf = lValueOf2;
            }
        }
        strengthTrainingActionPOJO.setModifiedTimestamp(lValueOf.longValue());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DBStrengthTrainingAction dBStrengthTrainingAction2 : list2) {
            StrengthTrainingActionPOJO.DataListBean dataListBean = new StrengthTrainingActionPOJO.DataListBean();
            dataListBean.setBreakthroughType(dBStrengthTrainingAction2.getBreakthroughType());
            dataListBean.setValueUnitType(dBStrengthTrainingAction2.getValueUnitType());
            dataListBean.setDisplay(dBStrengthTrainingAction2.getDisplay());
            dataListBean.setWeightValue((int) dBStrengthTrainingAction2.getWeightValue());
            dataListBean.setDuration(dBStrengthTrainingAction2.getDuration());
            dataListBean.setActionIndex(dBStrengthTrainingAction2.getActionIndex());
            dataListBean.setWeightType(dBStrengthTrainingAction2.getWeightType());
            dataListBean.setWorkoutType(dBStrengthTrainingAction2.getWorkoutType());
            dataListBean.setSetIndex(dBStrengthTrainingAction2.getSetIndex());
            dataListBean.setActionId(dBStrengthTrainingAction2.getActionId());
            dataListBean.setRestDuration(dBStrengthTrainingAction2.getRestDuration());
            dataListBean.setValue(dBStrengthTrainingAction2.getValue());
            arrayList.add(dataListBean);
        }
        strengthTrainingActionPOJO.setDetails(arrayList);
        return strengthTrainingActionPOJO;
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncStrengthTrainingAction", "pushData() enter!");
        long j = 0;
        do {
            List<DBStrengthTrainingAction> listK0 = k0(j);
            if (listK0.isEmpty()) {
                wm4.c("SyncStrengthTrainingAction", "pushData has no data");
                i = 0;
            } else {
                UploadBuildResult uploadBuildResultB0 = b0(listK0);
                wm4.c("SyncStrengthTrainingAction", "pushData() groups=" + uploadBuildResultB0.getGroupCount() + ", chunks=" + uploadBuildResultB0.a().size() + ", skippedGroups=" + uploadBuildResultB0.getSkippedGroupCount() + ", maxDetailsSize=" + uploadBuildResultB0.getMaxDetailsSize() + ", records=" + listK0.size());
                for (UploadChunk uploadChunk : uploadBuildResultB0.a()) {
                    j0(uploadChunk.a(), uploadChunk.b());
                }
                int size = listK0.size();
                long workoutStartTime = listK0.get(size - 1).getWorkoutStartTime();
                wm4.c("SyncStrengthTrainingAction", "pushData nextCursor:" + workoutStartTime);
                i = size;
                j = workoutStartTime;
            }
        } while (i >= 5000);
    }
}
