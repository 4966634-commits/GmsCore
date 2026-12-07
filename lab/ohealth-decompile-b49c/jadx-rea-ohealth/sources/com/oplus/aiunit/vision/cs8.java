package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.healtharchive.FileInfo;
import com.heytap.databaseengine.model.healtharchive.HealthArchiveFile;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/cs8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveFile;", "Lcom/heytap/databaseengine/model/healtharchive/HealthArchiveFile;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "option", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wr8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/wr8;", "mHealthArchiveDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class cs8 extends e8k<DBHealthArchiveFile, HealthArchiveFile> {

    /* renamed from: d, reason: from kotlin metadata */
    public final wr8 mHealthArchiveDao = this.c.O();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        wr8 wr8Var = this.mHealthArchiveDao;
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        List<DBHealthArchiveFile> listL = wr8.l(wr8Var, ssoid, option.getClientDataId(), null, null, 12, null);
        return (!l80.b(listL) && this.mHealthArchiveDao.h(listL) <= 0) ? 101003 : 0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<HealthArchiveFile> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthArchiveFileStore", "save data list is null or empty!");
            return 101001;
        }
        ArrayList arrayList = new ArrayList();
        for (HealthArchiveFile healthArchiveFile : list) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthArchiveFile(strB, healthArchiveFile.getClientFileId(), healthArchiveFile.getFileName(), healthArchiveFile.getDocId(), healthArchiveFile.getFileIndex(), nk8.g(healthArchiveFile.getOriginalUrl()), healthArchiveFile.getLocalPath(), nk8.g(healthArchiveFile.getCropUrl()), nk8.g(healthArchiveFile.getEnhanceUrl()), nk8.g(healthArchiveFile.getPdfImageUrl()), 0L, 1024, null));
        }
        List<Long> listE = this.mHealthArchiveDao.e(arrayList);
        Intrinsics.checkNotNull(listE);
        return !listE.isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<HealthArchiveFile> g(@NotNull List<DBHealthArchiveFile> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthArchiveFileStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBHealthArchiveFile dBHealthArchiveFile : dbList) {
            if (dBHealthArchiveFile != null) {
                String fileClintID = dBHealthArchiveFile.getFileClintID();
                String fileName = dBHealthArchiveFile.getFileName();
                String docId = dBHealthArchiveFile.getDocId();
                int index = dBHealthArchiveFile.getIndex();
                Object objA = nk8.a(dBHealthArchiveFile.getOriginalUrl(), FileInfo.class);
                Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
                arrayList.add(new HealthArchiveFile(fileClintID, fileName, docId, index, (FileInfo) objA, dBHealthArchiveFile.getLocalPath(), (FileInfo) nk8.a(dBHealthArchiveFile.getCropUrl(), FileInfo.class), (FileInfo) nk8.a(dBHealthArchiveFile.getEnhanceUrl(), FileInfo.class), nk8.d(dBHealthArchiveFile.getImageUrl(), FileInfo.class), false, false, 1536, null));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBHealthArchiveFile> k(@NotNull DataReadOption option) {
        String str;
        String str2;
        String str3;
        List<String> list;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        List<String> list2 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition.containsKey("fileID")) {
                String str7 = readCondition.get("fileID");
                Intrinsics.checkNotNull(str7, "null cannot be cast to non-null type kotlin.String");
                str4 = str7;
            } else {
                str4 = null;
            }
            if (readCondition.containsKey("fileName")) {
                String str8 = readCondition.get("fileName");
                Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                str5 = str8;
            } else {
                str5 = null;
            }
            if (readCondition.containsKey("docId")) {
                String str9 = readCondition.get("docId");
                Intrinsics.checkNotNull(str9, "null cannot be cast to non-null type kotlin.String");
                str6 = str9;
            } else {
                str6 = null;
            }
            if (readCondition.containsKey("filePath")) {
                String str10 = readCondition.get("filePath");
                Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                List<String> listD = nk8.d(str10, String.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                if (!l80.b(listD)) {
                    list2 = listD;
                }
            }
            String str11 = str6;
            str3 = str5;
            str = str11;
            str2 = str4;
            list = list2;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            list = null;
        }
        wr8 wr8Var = this.mHealthArchiveDao;
        Intrinsics.checkNotNull(ssoid);
        return wr8Var.g(ssoid, str, str2, str3, list);
    }
}
