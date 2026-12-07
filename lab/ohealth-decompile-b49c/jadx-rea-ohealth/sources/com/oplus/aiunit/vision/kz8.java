package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class kz8 implements fz8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthReviewPlan> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthReviewPlan> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthReviewPlan> d = new c();

    public class a extends EntityInsertAdapter<DBHealthReviewPlan> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthReviewPlan dBHealthReviewPlan) {
            if (dBHealthReviewPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthReviewPlan.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBHealthReviewPlan.getPlanId());
            if (dBHealthReviewPlan.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthReviewPlan.getOwner());
            }
            if (dBHealthReviewPlan.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthReviewPlan.getDocId());
            }
            if (dBHealthReviewPlan.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthReviewPlan.getCategory());
            }
            if (dBHealthReviewPlan.getTitle() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthReviewPlan.getTitle());
            }
            if (dBHealthReviewPlan.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthReviewPlan.getIndicatorName());
            }
            if (dBHealthReviewPlan.getDepartment() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthReviewPlan.getDepartment());
            }
            sQLiteStatement.mo4745bindLong(9, dBHealthReviewPlan.getReviewTime());
            if (dBHealthReviewPlan.getDesc() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthReviewPlan.getDesc());
            }
            if (dBHealthReviewPlan.getCalendarRemind() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthReviewPlan.getCalendarRemind());
            }
            sQLiteStatement.mo4745bindLong(12, dBHealthReviewPlan.getState());
            sQLiteStatement.mo4745bindLong(13, dBHealthReviewPlan.getSource());
            sQLiteStatement.mo4745bindLong(14, dBHealthReviewPlan.getIgnoreState());
            sQLiteStatement.mo4745bindLong(15, dBHealthReviewPlan.getSyncStatus());
            sQLiteStatement.mo4745bindLong(16, dBHealthReviewPlan.getUpdated());
            sQLiteStatement.mo4745bindLong(17, dBHealthReviewPlan.getDeleted());
            sQLiteStatement.mo4745bindLong(18, dBHealthReviewPlan.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthReviewPlan` (`ssoid`,`plan_id`,`owner`,`doc_id`,`category`,`title`,`indicator_name`,`department`,`review_time`,`desc`,`calendar_remind`,`state`,`source`,`ignore_state`,`sync_status`,`updated`,`deleted`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthReviewPlan> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthReviewPlan dBHealthReviewPlan) {
            if (dBHealthReviewPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthReviewPlan.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBHealthReviewPlan.getPlanId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthReviewPlan` WHERE `ssoid` = ? AND `plan_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthReviewPlan> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthReviewPlan dBHealthReviewPlan) {
            if (dBHealthReviewPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthReviewPlan.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBHealthReviewPlan.getPlanId());
            if (dBHealthReviewPlan.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthReviewPlan.getOwner());
            }
            if (dBHealthReviewPlan.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthReviewPlan.getDocId());
            }
            if (dBHealthReviewPlan.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthReviewPlan.getCategory());
            }
            if (dBHealthReviewPlan.getTitle() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthReviewPlan.getTitle());
            }
            if (dBHealthReviewPlan.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthReviewPlan.getIndicatorName());
            }
            if (dBHealthReviewPlan.getDepartment() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthReviewPlan.getDepartment());
            }
            sQLiteStatement.mo4745bindLong(9, dBHealthReviewPlan.getReviewTime());
            if (dBHealthReviewPlan.getDesc() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthReviewPlan.getDesc());
            }
            if (dBHealthReviewPlan.getCalendarRemind() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthReviewPlan.getCalendarRemind());
            }
            sQLiteStatement.mo4745bindLong(12, dBHealthReviewPlan.getState());
            sQLiteStatement.mo4745bindLong(13, dBHealthReviewPlan.getSource());
            sQLiteStatement.mo4745bindLong(14, dBHealthReviewPlan.getIgnoreState());
            sQLiteStatement.mo4745bindLong(15, dBHealthReviewPlan.getSyncStatus());
            sQLiteStatement.mo4745bindLong(16, dBHealthReviewPlan.getUpdated());
            sQLiteStatement.mo4745bindLong(17, dBHealthReviewPlan.getDeleted());
            sQLiteStatement.mo4745bindLong(18, dBHealthReviewPlan.getModifiedTimestamp());
            if (dBHealthReviewPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBHealthReviewPlan.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(20, dBHealthReviewPlan.getPlanId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthReviewPlan` SET `ssoid` = ?,`plan_id` = ?,`owner` = ?,`doc_id` = ?,`category` = ?,`title` = ?,`indicator_name` = ?,`department` = ?,`review_time` = ?,`desc` = ?,`calendar_remind` = ?,`state` = ?,`source` = ?,`ignore_state` = ?,`sync_status` = ?,`updated` = ?,`deleted` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `plan_id` = ?";
        }
    }

    public kz8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, Long l, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT * FROM DBHealthReviewPlan\n    WHERE ssoid = ? \n    AND (? IS NULL OR plan_id = ?) \n    AND (? IS NULL OR owner = ?) \n    AND (? IS NULL OR doc_id = ?) \n    AND (? IS NULL OR category = ?) \n    AND (? IS NULL OR state = ?) \n    AND (? IS NULL OR ignore_state = ?) \n    AND (? IS NULL OR deleted = ?)\n    ORDER BY review_time  ASC, modified_timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (l == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(2, l.longValue());
            }
            if (l == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(3, l.longValue());
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str3);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(7);
            } else {
                sQLiteStatementPrepare.mo4747bindText(7, str3);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4747bindText(8, str4);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(9);
            } else {
                sQLiteStatementPrepare.mo4747bindText(9, str4);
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
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(12);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(12, num2.intValue());
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(13);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(13, num2.intValue());
            }
            if (num3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(14);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(14, num3.intValue());
            }
            if (num3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(15);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(15, num3.intValue());
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "plan_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.TITLE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "indicator_name");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.DEPARTMENT);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.REVIEW_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.DESC);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.CALENDAR_REMIND);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "state");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.IGNORE_STATE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow15;
                int i4 = columnIndexOrThrow3;
                int i5 = columnIndexOrThrow4;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i6;
                int i8 = columnIndexOrThrow18;
                arrayList.add(new DBHealthReviewPlan(text, j, text2, text3, sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i3), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i7), sQLiteStatementPrepare.getLong(i8)));
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow = i;
                columnIndexOrThrow17 = i7;
                columnIndexOrThrow18 = i8;
                columnIndexOrThrow15 = i3;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow4 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthReviewPlan where ssoid = ? ");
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

    @NonNull
    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.fz8
    public int a(final DBHealthReviewPlan... dBHealthReviewPlanArr) {
        dBHealthReviewPlanArr.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.iz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(dBHealthReviewPlanArr, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fz8
    public List<Long> b(final List<DBHealthReviewPlan> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fz8
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kz8.h(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.fz8
    public List<DBHealthReviewPlan> e(final String str, final Long l, final String str2, final String str3, final String str4, final Integer num, final Integer num2, final Integer num3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kz8.g(str, l, str2, str3, str4, num, num2, num3, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List k(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer l(DBHealthReviewPlan[] dBHealthReviewPlanArr, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, dBHealthReviewPlanArr));
    }
}
