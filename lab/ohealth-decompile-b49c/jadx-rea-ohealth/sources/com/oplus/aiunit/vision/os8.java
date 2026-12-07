package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.healtharchive.HealthArchiveFile;
import com.heytap.databaseengine.model.healtharchive.HealthArchiveRecord;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/os8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveRecord;", "Lcom/heytap/databaseengine/model/healtharchive/HealthArchiveRecord;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "docId", "", "n", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/fs8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/fs8;", "mHealthArchiveDao", "Lcom/oplus/aiunit/vision/dx8;", "e", "Lcom/oplus/aiunit/vision/dx8;", "mIndicatorDetailStore", "Lcom/oplus/aiunit/vision/cs8;", "f", "Lcom/oplus/aiunit/vision/cs8;", "mFileStore", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthArchiveRecordStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthArchiveRecordStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthArchiveRecordStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
/* loaded from: classes8.dex */
public final class os8 extends e8k<DBHealthArchiveRecord, HealthArchiveRecord> {

    /* renamed from: d, reason: from kotlin metadata */
    public final fs8 mHealthArchiveDao = this.c.P();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final dx8 mIndicatorDetailStore = new dx8();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final cs8 mFileStore = new cs8();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        boolean z = this.mIndicatorDetailStore.b(option) == 0;
        boolean z2 = this.mFileStore.b(option) == 0;
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        boolean zN = n(ssoid, option.getClientDataId());
        if (zN) {
            z12.g(this.a);
        }
        return (zN && z && z2) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<HealthArchiveRecord> list) {
        String str;
        String str2;
        String str3;
        String guessQuestions;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthArchiveRecordStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<HealthArchiveRecord> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HealthArchiveRecord next = it.next();
            fs8 fs8Var = this.mHealthArchiveDao;
            qm qmVar = qm.a;
            String strB = qmVar.b();
            Intrinsics.checkNotNull(strB);
            DBHealthArchiveRecord dBHealthArchiveRecordI = fs8Var.i(strB, next.getDocId());
            String ssoid = next.getSsoid();
            if (ssoid.length() == 0) {
                ssoid = qmVar.b();
                Intrinsics.checkNotNull(ssoid);
            }
            String str4 = ssoid;
            String name = next.getName();
            String docId = next.getDocId();
            int fileSource = next.getFileSource();
            String type = next.getType();
            int archiveType = next.getArchiveType();
            String owner = next.getOwner();
            String age = next.getAge();
            String sex = next.getSex();
            String institute = next.getInstitute();
            String structData = next.getStructData();
            if (structData != null) {
                str = structData;
            } else if (dBHealthArchiveRecordI != null) {
                structData = dBHealthArchiveRecordI.getStructData();
                str = structData;
            } else {
                str = null;
            }
            String strG = nk8.g(next.getClientFileList());
            long dataCreatedTimestamp = next.getDataCreatedTimestamp();
            long uploadTimestamp = next.getUploadTimestamp();
            long modifiedTimestamp = dBHealthArchiveRecordI != null ? dBHealthArchiveRecordI.getModifiedTimestamp() : 0L;
            int tag = next.getTag();
            String originalTitle = next.getOriginalTitle();
            String simplifyTitle = next.getSimplifyTitle();
            String imgUrl = next.getImgUrl();
            int syncStatus = dBHealthArchiveRecordI != null ? dBHealthArchiveRecordI.getSyncStatus() : 0;
            String analysis = next.getAnalysis();
            if (analysis != null) {
                str2 = analysis;
            } else if (dBHealthArchiveRecordI != null) {
                analysis = dBHealthArchiveRecordI.getAnalysis();
                str2 = analysis;
            } else {
                str2 = null;
            }
            long analysisTimestamp = next.getAnalysisTimestamp();
            String suggestion = next.getSuggestion();
            if (suggestion != null) {
                str3 = suggestion;
            } else if (dBHealthArchiveRecordI != null) {
                suggestion = dBHealthArchiveRecordI.getSuggestion();
                str3 = suggestion;
            } else {
                str3 = null;
            }
            String guessQuestions2 = next.getGuessQuestions();
            if (guessQuestions2 == null) {
                guessQuestions = dBHealthArchiveRecordI != null ? dBHealthArchiveRecordI.getGuessQuestions() : null;
            } else {
                guessQuestions = guessQuestions2;
            }
            arrayList.add(new DBHealthArchiveRecord(str4, name, docId, fileSource, type, archiveType, owner, age, sex, institute, str, strG, dataCreatedTimestamp, uploadTimestamp, tag, originalTitle, simplifyTitle, imgUrl, str2, analysisTimestamp, str3, guessQuestions, syncStatus, 1, 0, modifiedTimestamp, 16777216, null));
        }
        List<Long> listF = this.mHealthArchiveDao.f(arrayList);
        Intrinsics.checkNotNull(listF);
        boolean zIsEmpty = listF.isEmpty();
        if (!zIsEmpty) {
            z12.g(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<HealthArchiveRecord> g(@NotNull List<DBHealthArchiveRecord> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthArchiveRecordStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DBHealthArchiveRecord> it = dbList.iterator();
        while (it.hasNext()) {
            DBHealthArchiveRecord next = it.next();
            if (next != null) {
                arrayList.add(new HealthArchiveRecord(next.getSsoid(), next.getName(), next.getDocId(), next.getFileSource(), next.getType(), next.getArchiveType(), next.getOwner(), next.getAge(), next.getSex(), next.getInstitute(), next.getStructData(), next.getDataCreatedTimestamp(), next.getUploadTimestamp(), next.getTag(), next.getOriginalTitle(), next.getSimplifyTitle(), next.getImgUrl(), nk8.d(next.getClientFileList(), HealthArchiveFile.class), 0, null, null, next.getAnalysis(), next.getAnalysisTimestamp(), next.getSuggestion(), next.getGuessQuestions(), 1835008, null));
                it = it;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.fs8] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, java.util.List] */
    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<DBHealthArchiveRecord> k(@NotNull DataReadOption option) {
        Integer num;
        List list;
        String str;
        Integer num2;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        int count = option.getCount();
        f2b.c("HealthArchiveRecordStore", "readActual option " + nk8.g(option));
        if (option.getGroupUnitType() >= 1) {
            String str7 = "";
            if (option instanceof DataReadOptionV2) {
                Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
                if (readCondition.containsKey("match_query")) {
                    String str8 = readCondition.get("match_query");
                    Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                    str7 = str8;
                }
            }
            String str9 = "%" + str7 + "%";
            return this.mHealthArchiveDao.d(SupportSQLiteQueryBuilder.INSTANCE.builder("DBHealthArchiveRecord").columns(new String[]{"ssoid", "doc_id", "type", DBHealthArchiveRecord.ARCHIVE_TYPE, "name", "file_source", "image_url", "tag", "original_title", "simplify_title", "client_file_list", "owner", "institute", "gender", "data_created_timestamp", "age", "upload_timestamp", "analysis_timestamp"}).orderBy("data_created_timestamp DESC,upload_timestamp DESC").limit(String.valueOf(count)).selection("(name LIKE ? OR owner LIKE ? OR original_title LIKE ? OR simplify_title LIKE ? OR institute LIKE ?) AND ssoid = " + ssoid + " AND deleted = 0", new String[]{str9, str9, str9, str9, str9}).create());
        }
        Integer numValueOf2 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition2 = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition2.containsKey("docId")) {
                String str10 = readCondition2.get("docId");
                Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                List listD = nk8.d(str10, String.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                if (l80.b(listD)) {
                    listD = null;
                }
                if (readCondition2.containsKey("type")) {
                    String str11 = readCondition2.get("type");
                    Intrinsics.checkNotNull(str11, "null cannot be cast to non-null type kotlin.String");
                    ?? D = nk8.d(str11, String.class);
                    Intrinsics.checkNotNullExpressionValue(D, "fromJsonToList(...)");
                    boolean zB = l80.b(D);
                    Integer num3 = D;
                    if (zB) {
                        num3 = null;
                    }
                    if (readCondition2.containsKey("archiveName")) {
                        String str12 = readCondition2.get("archiveName");
                        Intrinsics.checkNotNull(str12, "null cannot be cast to non-null type kotlin.String");
                        str4 = str12;
                    } else {
                        str4 = null;
                    }
                    if (readCondition2.containsKey("markTag")) {
                        String str13 = readCondition2.get("markTag");
                        Intrinsics.checkNotNull(str13, "null cannot be cast to non-null type kotlin.String");
                        numValueOf = Integer.valueOf(Integer.parseInt(str13));
                    } else {
                        numValueOf = null;
                    }
                    if (readCondition2.containsKey("fileSource")) {
                        String str14 = readCondition2.get("fileSource");
                        Intrinsics.checkNotNull(str14, "null cannot be cast to non-null type kotlin.String");
                        str5 = str14;
                    } else {
                        str5 = null;
                    }
                    if (readCondition2.containsKey("owner")) {
                        String str15 = readCondition2.get("owner");
                        Intrinsics.checkNotNull(str15, "null cannot be cast to non-null type kotlin.String");
                        str6 = str15;
                    } else {
                        str6 = null;
                    }
                    if (readCondition2.containsKey("data_basic")) {
                        String str16 = readCondition2.get("data_basic");
                        Intrinsics.checkNotNull(str16, "null cannot be cast to non-null type kotlin.String");
                        numValueOf2 = Integer.valueOf(Integer.parseInt(str16));
                    }
                    list = listD;
                    num = numValueOf2;
                    numValueOf2 = num3;
                    str = str4;
                    num2 = numValueOf;
                    str2 = str5;
                    str3 = str6;
                }
            }
        } else {
            num = null;
            list = null;
            str = null;
            num2 = null;
            str2 = null;
            str3 = null;
        }
        ?? r02 = this.mHealthArchiveDao;
        Intrinsics.checkNotNull(ssoid);
        return r02.b(ssoid, list, numValueOf2, str, num2, str2, str3, num != null && num.intValue() == 1);
    }

    public final boolean n(String ssoid, String docId) {
        List<DBHealthArchiveRecord> listM = fs8.m(this.mHealthArchiveDao, ssoid, docId, null, null, null, null, null, 124, null);
        if (l80.b(listM)) {
            return true;
        }
        Intrinsics.checkNotNull(listM);
        for (DBHealthArchiveRecord dBHealthArchiveRecord : listM) {
            dBHealthArchiveRecord.setOwner(null);
            dBHealthArchiveRecord.setName(null);
            dBHealthArchiveRecord.setAge(null);
            dBHealthArchiveRecord.setInstitute(null);
            dBHealthArchiveRecord.setStructData(null);
            dBHealthArchiveRecord.setImgUrl(null);
            dBHealthArchiveRecord.setClientFileList(null);
            dBHealthArchiveRecord.setAnalysis(null);
            dBHealthArchiveRecord.setSuggestion(null);
            dBHealthArchiveRecord.setGuessQuestions(null);
            dBHealthArchiveRecord.setDeleted(1);
            dBHealthArchiveRecord.setUpdated(1);
        }
        return this.mHealthArchiveDao.g(listM) > 0;
    }
}
