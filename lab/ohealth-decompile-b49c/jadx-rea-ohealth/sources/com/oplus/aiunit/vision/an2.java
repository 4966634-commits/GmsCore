package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class an2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final String h;
    public final String i;
    public final ContentValues j;

    public static class a {
        public final ContentValues a = new ContentValues();
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public long h;
        public String i;
        public String j;

        public an2 k() {
            return new an2(this);
        }

        public a l(String str) {
            this.d = str;
            this.a.put("description", str);
            return this;
        }

        public a m(String str) {
            this.j = str;
            this.a.put("duration", str);
            return this;
        }

        public a n(String str) {
            this.g = str;
            this.a.put("dtend", str);
            return this;
        }

        public a o(String str) {
            this.e = str;
            this.a.put("eventLocation", str);
            return this;
        }

        public a p(String str) {
            this.i = str;
            this.a.put("rrule", str);
            return this;
        }

        public a q(String str) {
            this.f = str;
            this.a.put("dtstart", str);
            return this;
        }

        public a r(String str) {
            this.c = str;
            this.a.put(DBHealthReviewPlan.TITLE, str);
            return this;
        }
    }

    public ContentValues a() {
        return this.j;
    }

    public String toString() {
        return "CalendarParam{id='" + this.a + "', title='" + this.b + "', description='" + this.c + "', location='" + this.d + "', startTime='" + this.e + "', endTime='" + this.f + "', previousDate=" + this.g + ", rrule='" + this.h + "', duration='" + this.i + "', contentValues=" + this.j + AbstractJsonLexerKt.END_OBJ;
    }

    public an2(a aVar) {
        this.a = aVar.b;
        this.b = aVar.c;
        this.c = aVar.d;
        this.d = aVar.e;
        this.e = aVar.f;
        this.f = aVar.g;
        this.g = aVar.h;
        this.j = aVar.a;
        this.h = aVar.i;
        this.i = aVar.j;
    }
}
