package com.heytap.databaseengineservice.sync.thirdsportimport;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.thirdsportimport.DBThirdSportImportRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.oplus.aiunit.vision.gan;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.s9n;
import com.oplus.aiunit.vision.wm4;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/databaseengineservice/sync/thirdsportimport/SyncThirdSportImportOperationRecord;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncThirdSportImportOperationRecord {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final CoroutineScope b = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("syncThirdSportImportOperationRecord")));

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/databaseengineservice/sync/thirdsportimport/SyncThirdSportImportOperationRecord$Companion;", "", "<init>", "()V", "", "ssoid", "", "d", "(Ljava/lang/String;)V", "c", "", "Lcom/heytap/databaseengineservice/db/table/thirdsportimport/DBThirdSportImportRecord;", "list", "Lcom/google/gson/JsonObject;", "b", "(Ljava/util/List;)Lcom/google/gson/JsonObject;", "TAG", "Ljava/lang/String;", "", "PAGE_SIZE", "I", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSyncThirdSportImportOperationRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncThirdSportImportOperationRecord.kt\ncom/heytap/databaseengineservice/sync/thirdsportimport/SyncThirdSportImportOperationRecord$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1869#2,2:95\n1869#2:97\n1869#2,2:98\n1870#2:101\n1#3:100\n*S KotlinDebug\n*F\n+ 1 SyncThirdSportImportOperationRecord.kt\ncom/heytap/databaseengineservice/sync/thirdsportimport/SyncThirdSportImportOperationRecord$Companion\n*L\n59#1:95,2\n70#1:97\n75#1:98,2\n70#1:101\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JsonObject b(List<DBThirdSportImportRecord> list) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            for (DBThirdSportImportRecord dBThirdSportImportRecord : list) {
                JsonObject jsonObject2 = new JsonObject();
                JsonArray jsonArray2 = new JsonArray();
                List listD = nk8.d(dBThirdSportImportRecord.getSportClientIdList(), String.class);
                if (listD == null) {
                    listD = CollectionsKt.emptyList();
                }
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    jsonArray2.add((String) it.next());
                }
                jsonObject2.add("sportClientIdList", jsonArray2);
                if (!TextUtils.isEmpty(dBThirdSportImportRecord.getFileName())) {
                    jsonObject2.addProperty("fileName", dBThirdSportImportRecord.getFileName());
                }
                Integer fileSize = dBThirdSportImportRecord.getFileSize();
                if (fileSize != null) {
                    jsonObject2.addProperty(Constant.FILE_SIZE, Integer.valueOf(fileSize.intValue()));
                }
                Integer fileSource = dBThirdSportImportRecord.getFileSource();
                if (fileSource != null) {
                    jsonObject2.addProperty("fileSource", Integer.valueOf(fileSource.intValue()));
                }
                if (!TextUtils.isEmpty(dBThirdSportImportRecord.getBatchId())) {
                    jsonObject2.addProperty("batchId", dBThirdSportImportRecord.getBatchId());
                }
                jsonObject2.addProperty("fileType", dBThirdSportImportRecord.getFileType());
                jsonObject2.addProperty("operationTime", Long.valueOf(dBThirdSportImportRecord.getOperationTime()));
                jsonArray.add(jsonObject2);
            }
            jsonObject.add("recordList", jsonArray);
            return jsonObject;
        }

        public final void c(String ssoid) {
            List<DBThirdSportImportRecord> listG;
            q42 q42Var = q42.a;
            gan ganVarZ0 = AppDatabase.M(q42Var.b().c()).Z0();
            s9n s9nVar = (s9n) q42Var.j().T(s9n.class);
            do {
                listG = ganVarZ0.g(ssoid, 0, 50, 0);
                if (listG.isEmpty()) {
                    wm4.b("syncThirdSportImportOperationRecord", "syncThirdSportImportOperationRecord has no data");
                    return;
                }
                wm4.c("syncThirdSportImportOperationRecord", "data size:" + listG.size());
                wm4.a("syncThirdSportImportOperationRecord", "data:" + listG);
                DBBaseResponse<PushSportHealthDataRspBody> dBBaseResponseA = s9nVar.a(b(listG)).a();
                Intrinsics.checkNotNullExpressionValue(dBBaseResponseA, "blockingFirst(...)");
                DBBaseResponse<PushSportHealthDataRspBody> dBBaseResponse = dBBaseResponseA;
                if (dBBaseResponse.getErrorCode() != 0) {
                    wm4.b("syncThirdSportImportOperationRecord", "syncThirdSportImportOperationRecord failed: " + dBBaseResponse.getErrorCode() + ":" + dBBaseResponse.getMessage());
                    return;
                }
                wm4.c("syncThirdSportImportOperationRecord", "syncThirdSportImportOperationRecord success, modifiedTime:" + dBBaseResponse.getBody().getModifiedTime());
                Iterator<T> it = listG.iterator();
                while (it.hasNext()) {
                    ((DBThirdSportImportRecord) it.next()).setSyncStatus(1);
                }
                ganVarZ0.b(listG);
            } while (listG.size() >= 50);
        }

        @JvmStatic
        public final void d(@Nullable String ssoid) {
            if (ssoid == null || ssoid.length() == 0) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(SyncThirdSportImportOperationRecord.b, null, null, new SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1(ssoid, null), 3, null);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void b(@Nullable String str) {
        INSTANCE.d(str);
    }
}
