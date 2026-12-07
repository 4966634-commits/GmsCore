package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
import com.oplus.aiunit.vision.fs8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ms8 implements fs8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthArchiveRecord> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthArchiveRecord> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthArchiveRecord> d = new c();

    public class a extends EntityInsertAdapter<DBHealthArchiveRecord> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveRecord dBHealthArchiveRecord) {
            if (dBHealthArchiveRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveRecord.getSsoid());
            }
            if (dBHealthArchiveRecord.getName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveRecord.getName());
            }
            if (dBHealthArchiveRecord.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthArchiveRecord.getDocId());
            }
            sQLiteStatement.mo4745bindLong(4, dBHealthArchiveRecord.getFileSource());
            if (dBHealthArchiveRecord.getType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthArchiveRecord.getType());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthArchiveRecord.getArchiveType());
            if (dBHealthArchiveRecord.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthArchiveRecord.getOwner());
            }
            if (dBHealthArchiveRecord.getAge() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthArchiveRecord.getAge());
            }
            if (dBHealthArchiveRecord.getSex() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthArchiveRecord.getSex());
            }
            if (dBHealthArchiveRecord.getInstitute() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthArchiveRecord.getInstitute());
            }
            if (dBHealthArchiveRecord.getStructData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthArchiveRecord.getStructData());
            }
            if (dBHealthArchiveRecord.getClientFileList() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthArchiveRecord.getClientFileList());
            }
            sQLiteStatement.mo4745bindLong(13, dBHealthArchiveRecord.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBHealthArchiveRecord.getUploadTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBHealthArchiveRecord.getTag());
            if (dBHealthArchiveRecord.getOriginalTitle() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBHealthArchiveRecord.getOriginalTitle());
            }
            if (dBHealthArchiveRecord.getSimplifyTitle() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBHealthArchiveRecord.getSimplifyTitle());
            }
            if (dBHealthArchiveRecord.getImgUrl() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBHealthArchiveRecord.getImgUrl());
            }
            if (dBHealthArchiveRecord.getAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBHealthArchiveRecord.getAnalysis());
            }
            sQLiteStatement.mo4745bindLong(20, dBHealthArchiveRecord.getAnalysisTimestamp());
            if (dBHealthArchiveRecord.getSuggestion() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBHealthArchiveRecord.getSuggestion());
            }
            if (dBHealthArchiveRecord.getGuessQuestions() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBHealthArchiveRecord.getGuessQuestions());
            }
            sQLiteStatement.mo4745bindLong(23, dBHealthArchiveRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(24, dBHealthArchiveRecord.getUpdated());
            sQLiteStatement.mo4745bindLong(25, dBHealthArchiveRecord.getDeleted());
            sQLiteStatement.mo4745bindLong(26, dBHealthArchiveRecord.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthArchiveRecord` (`ssoid`,`name`,`doc_id`,`file_source`,`type`,`archive_type`,`owner`,`age`,`gender`,`institute`,`struct_data`,`client_file_list`,`data_created_timestamp`,`upload_timestamp`,`tag`,`original_title`,`simplify_title`,`image_url`,`analysis`,`analysis_timestamp`,`suggestion`,`guess_questions`,`sync_status`,`updated`,`deleted`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthArchiveRecord> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveRecord dBHealthArchiveRecord) {
            if (dBHealthArchiveRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveRecord.getSsoid());
            }
            if (dBHealthArchiveRecord.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveRecord.getDocId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthArchiveRecord` WHERE `ssoid` = ? AND `doc_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthArchiveRecord> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveRecord dBHealthArchiveRecord) {
            if (dBHealthArchiveRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveRecord.getSsoid());
            }
            if (dBHealthArchiveRecord.getName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveRecord.getName());
            }
            if (dBHealthArchiveRecord.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthArchiveRecord.getDocId());
            }
            sQLiteStatement.mo4745bindLong(4, dBHealthArchiveRecord.getFileSource());
            if (dBHealthArchiveRecord.getType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthArchiveRecord.getType());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthArchiveRecord.getArchiveType());
            if (dBHealthArchiveRecord.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthArchiveRecord.getOwner());
            }
            if (dBHealthArchiveRecord.getAge() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthArchiveRecord.getAge());
            }
            if (dBHealthArchiveRecord.getSex() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthArchiveRecord.getSex());
            }
            if (dBHealthArchiveRecord.getInstitute() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthArchiveRecord.getInstitute());
            }
            if (dBHealthArchiveRecord.getStructData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthArchiveRecord.getStructData());
            }
            if (dBHealthArchiveRecord.getClientFileList() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthArchiveRecord.getClientFileList());
            }
            sQLiteStatement.mo4745bindLong(13, dBHealthArchiveRecord.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBHealthArchiveRecord.getUploadTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBHealthArchiveRecord.getTag());
            if (dBHealthArchiveRecord.getOriginalTitle() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBHealthArchiveRecord.getOriginalTitle());
            }
            if (dBHealthArchiveRecord.getSimplifyTitle() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBHealthArchiveRecord.getSimplifyTitle());
            }
            if (dBHealthArchiveRecord.getImgUrl() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBHealthArchiveRecord.getImgUrl());
            }
            if (dBHealthArchiveRecord.getAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBHealthArchiveRecord.getAnalysis());
            }
            sQLiteStatement.mo4745bindLong(20, dBHealthArchiveRecord.getAnalysisTimestamp());
            if (dBHealthArchiveRecord.getSuggestion() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBHealthArchiveRecord.getSuggestion());
            }
            if (dBHealthArchiveRecord.getGuessQuestions() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBHealthArchiveRecord.getGuessQuestions());
            }
            sQLiteStatement.mo4745bindLong(23, dBHealthArchiveRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(24, dBHealthArchiveRecord.getUpdated());
            sQLiteStatement.mo4745bindLong(25, dBHealthArchiveRecord.getDeleted());
            sQLiteStatement.mo4745bindLong(26, dBHealthArchiveRecord.getModifiedTimestamp());
            if (dBHealthArchiveRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBHealthArchiveRecord.getSsoid());
            }
            if (dBHealthArchiveRecord.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBHealthArchiveRecord.getDocId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthArchiveRecord` SET `ssoid` = ?,`name` = ?,`doc_id` = ?,`file_source` = ?,`type` = ?,`archive_type` = ?,`owner` = ?,`age` = ?,`gender` = ?,`institute` = ?,`struct_data` = ?,`client_file_list` = ?,`data_created_timestamp` = ?,`upload_timestamp` = ?,`tag` = ?,`original_title` = ?,`simplify_title` = ?,`image_url` = ?,`analysis` = ?,`analysis_timestamp` = ?,`suggestion` = ?,`guess_questions` = ?,`sync_status` = ?,`updated` = ?,`deleted` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `doc_id` = ?";
        }
    }

    public ms8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Long n(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthArchiveRecord where ssoid = ? ");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, String str2, String str3, String str4, String str5, Integer num, String str6, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        int i2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT * FROM DBHealthArchiveRecord \n        WHERE ssoid= ? \n        AND ( ? IS NULL OR doc_id= ?) \n        AND ( ? IS NULL OR type= ?) \n        AND (? IS NULL OR name= ?) \n        AND (? IS NULL OR file_source= ?) \n        AND (? IS NULL OR tag= ?) \n        AND (? IS NULL OR owner= ?) \n        AND deleted=0 \n        ORDER BY data_created_timestamp DESC,upload_timestamp DESC\n        ");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str3);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str3);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str4);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(7);
            } else {
                sQLiteStatementPrepare.mo4747bindText(7, str4);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4747bindText(8, str5);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(9);
            } else {
                sQLiteStatementPrepare.mo4747bindText(9, str5);
            }
            if (num == null) {
                sQLiteStatementPrepare.mo4746bindNull(10);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(10, num.intValue());
            }
            if (num == null) {
                sQLiteStatementPrepare.mo4746bindNull(11);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(11, num.intValue());
            }
            if (str6 == null) {
                sQLiteStatementPrepare.mo4746bindNull(12);
            } else {
                sQLiteStatementPrepare.mo4747bindText(12, str6);
            }
            if (str6 == null) {
                sQLiteStatementPrepare.mo4746bindNull(13);
            } else {
                sQLiteStatementPrepare.mo4747bindText(13, str6);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_source");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveRecord.ARCHIVE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "institute");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "struct_data");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_file_list");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "upload_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tag");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "original_title");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplify_title");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "suggestion");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "guess_questions");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = null;
                    i2 = columnIndexOrThrow;
                    i = columnIndexOrThrow2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow;
                }
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow14);
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow3;
                int i7 = columnIndexOrThrow4;
                int i8 = (int) sQLiteStatementPrepare.getLong(i5);
                int i9 = columnIndexOrThrow16;
                String text11 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                int i10 = columnIndexOrThrow17;
                String text12 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                columnIndexOrThrow17 = i10;
                int i11 = columnIndexOrThrow18;
                String text13 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                columnIndexOrThrow18 = i11;
                int i12 = columnIndexOrThrow19;
                String text14 = sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12);
                columnIndexOrThrow19 = i12;
                int i13 = columnIndexOrThrow20;
                long j3 = sQLiteStatementPrepare.getLong(i13);
                columnIndexOrThrow20 = i13;
                int i14 = columnIndexOrThrow21;
                String text15 = sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14);
                columnIndexOrThrow21 = i14;
                int i15 = columnIndexOrThrow22;
                String text16 = sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15);
                columnIndexOrThrow22 = i15;
                int i16 = columnIndexOrThrow23;
                int i17 = columnIndexOrThrow24;
                columnIndexOrThrow16 = i9;
                int i18 = columnIndexOrThrow25;
                int i19 = columnIndexOrThrow26;
                arrayList.add(new DBHealthArchiveRecord(text2, text3, text, i3, text4, i4, text5, text6, text7, text8, text9, text10, j, j2, i8, text11, text12, text13, text14, j3, text15, text16, (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), sQLiteStatementPrepare.getLong(i19)));
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow26 = i19;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow23 = i16;
                columnIndexOrThrow24 = i17;
                columnIndexOrThrow = i2;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow25 = i18;
                columnIndexOrThrow2 = i;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBHealthArchiveRecord s(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM DBHealthArchiveRecord WHERE doc_id = ? AND ssoid= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_source");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveRecord.ARCHIVE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "institute");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "struct_data");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_file_list");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "upload_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tag");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "original_title");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplify_title");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis_timestamp");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "suggestion");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "guess_questions");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBHealthArchiveRecord dBHealthArchiveRecord = null;
            if (sQLiteStatementPrepare.step()) {
                dBHealthArchiveRecord = new DBHealthArchiveRecord(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15), sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16), sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17), sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18), sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19), sQLiteStatementPrepare.getLong(columnIndexOrThrow20), sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21), sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow23), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25), sQLiteStatementPrepare.getLong(columnIndexOrThrow26));
            }
            sQLiteStatementPrepare.close();
            return dBHealthArchiveRecord;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> u() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.fs8
    public List<DBHealthArchiveRecord> b(String str, List<String> list, List<String> list2, String str2, Integer num, String str3, String str4, boolean z) {
        return fs8.a.a(this, str, list, list2, str2, num, str3, str4, z);
    }

    @Override // com.oplus.aiunit.vision.fs8
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ls8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ms8.n(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.fs8
    public List<DBHealthArchiveRecord> d(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gs8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fs8
    public List<Long> f(final List<DBHealthArchiveRecord> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ks8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fs8
    public int g(final List<DBHealthArchiveRecord> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.is8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fs8
    public List<DBHealthArchiveRecord> h(final String str, final String str2, final String str3, final String str4, final Integer num, final String str5, final String str6) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hs8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ms8.q(str, str2, str3, str4, str5, num, str6, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fs8
    public DBHealthArchiveRecord i(final String str, final String str2) {
        return (DBHealthArchiveRecord) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.js8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ms8.s(str2, str, (SQLiteConnection) obj);
            }
        });
    }

    public final DBHealthArchiveRecord t(@NonNull SQLiteStatement sQLiteStatement) {
        String text;
        int i;
        String text2;
        int i2;
        String text3;
        int i3;
        String text4;
        int i4;
        String text5;
        int i5;
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "name");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "doc_id");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "file_source");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "type");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveRecord.ARCHIVE_TYPE);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "owner");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "age");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "gender");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "institute");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "struct_data");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_file_list");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "upload_timestamp");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "tag");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "original_title");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "simplify_title");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "image_url");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "analysis");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "analysis_timestamp");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "suggestion");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "guess_questions");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "deleted");
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text6 = null;
        String text7 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text8 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        String text9 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        int i6 = columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4);
        String text10 = (columnIndex5 == -1 || sQLiteStatement.isNull(columnIndex5)) ? null : sQLiteStatement.getText(columnIndex5);
        int i7 = columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6);
        String text11 = (columnIndex7 == -1 || sQLiteStatement.isNull(columnIndex7)) ? null : sQLiteStatement.getText(columnIndex7);
        String text12 = (columnIndex8 == -1 || sQLiteStatement.isNull(columnIndex8)) ? null : sQLiteStatement.getText(columnIndex8);
        String text13 = (columnIndex9 == -1 || sQLiteStatement.isNull(columnIndex9)) ? null : sQLiteStatement.getText(columnIndex9);
        String text14 = (columnIndex10 == -1 || sQLiteStatement.isNull(columnIndex10)) ? null : sQLiteStatement.getText(columnIndex10);
        String text15 = (columnIndex11 == -1 || sQLiteStatement.isNull(columnIndex11)) ? null : sQLiteStatement.getText(columnIndex11);
        String text16 = (columnIndex12 == -1 || sQLiteStatement.isNull(columnIndex12)) ? null : sQLiteStatement.getText(columnIndex12);
        long j = columnIndex13 == -1 ? 0L : sQLiteStatement.getLong(columnIndex13);
        long j2 = columnIndex14 == -1 ? 0L : sQLiteStatement.getLong(columnIndex14);
        int i8 = columnIndex15 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex15);
        if (columnIndex16 == -1 || sQLiteStatement.isNull(columnIndex16)) {
            i = columnIndex17;
            text = null;
        } else {
            text = sQLiteStatement.getText(columnIndex16);
            i = columnIndex17;
        }
        if (i == -1 || sQLiteStatement.isNull(i)) {
            i2 = columnIndex18;
            text2 = null;
        } else {
            text2 = sQLiteStatement.getText(i);
            i2 = columnIndex18;
        }
        if (i2 == -1 || sQLiteStatement.isNull(i2)) {
            i3 = columnIndex19;
            text3 = null;
        } else {
            text3 = sQLiteStatement.getText(i2);
            i3 = columnIndex19;
        }
        if (i3 == -1 || sQLiteStatement.isNull(i3)) {
            i4 = columnIndex20;
            text4 = null;
        } else {
            text4 = sQLiteStatement.getText(i3);
            i4 = columnIndex20;
        }
        long j3 = i4 == -1 ? 0L : sQLiteStatement.getLong(i4);
        if (columnIndex21 == -1 || sQLiteStatement.isNull(columnIndex21)) {
            i5 = columnIndex22;
            text5 = null;
        } else {
            text5 = sQLiteStatement.getText(columnIndex21);
            i5 = columnIndex22;
        }
        if (i5 != -1 && !sQLiteStatement.isNull(i5)) {
            text6 = sQLiteStatement.getText(i5);
        }
        return new DBHealthArchiveRecord(text7, text8, text9, i6, text10, i7, text11, text12, text13, text14, text15, text16, j, j2, i8, text, text2, text3, text4, j3, text5, text6, columnIndex23 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex23), columnIndex24 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex24), columnIndex25 != -1 ? (int) sQLiteStatement.getLong(columnIndex25) : 0, columnIndex26 != -1 ? sQLiteStatement.getLong(columnIndex26) : 0L);
    }

    public final /* synthetic */ List v(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List w(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(t(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer x(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
