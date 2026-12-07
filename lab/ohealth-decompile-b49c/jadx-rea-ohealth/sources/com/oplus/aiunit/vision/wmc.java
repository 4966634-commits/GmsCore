package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Entity(primaryKeys = {ProtocolEventManager.Event.MAC_ADDRESS, "index"}, tableName = "music_record")
/* loaded from: classes2.dex */
public class wmc {

    @ColumnInfo(name = "index")
    public int a;

    @ColumnInfo(name = "_id")
    public long c;

    @ColumnInfo(defaultValue = "", name = DBHealthReviewPlan.TITLE)
    public String d;

    @ColumnInfo(defaultValue = "", name = "artist")
    public String f;

    @ColumnInfo(defaultValue = "", name = "album")
    public String g;

    @ColumnInfo(defaultValue = "", name = "path")
    public String h;

    @ColumnInfo(name = "size")
    public int i;

    @ColumnInfo(defaultValue = "", name = "filename")
    public String j;

    @ColumnInfo(defaultValue = "", name = "folder")
    public String l;

    @Ignore
    public String m;

    @Ignore
    public String n;

    @Ignore
    public String o;

    @Ignore
    public String p;

    @NonNull
    @ColumnInfo(defaultValue = "", name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String b = "";

    @NonNull
    @ColumnInfo(defaultValue = "", name = "limit_title")
    public String e = "";

    @NonNull
    @ColumnInfo(defaultValue = "", name = "limit_filename")
    public String k = "";

    public String a() {
        return this.g;
    }

    public String b() {
        return this.o;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.n;
    }

    public String e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            wmc wmcVar = (wmc) obj;
            if (Objects.equals(this.b, wmcVar.b) && Objects.equals(this.e, wmcVar.e) && Objects.equals(this.k, wmcVar.k)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.l;
    }

    public String g() {
        return this.p;
    }

    public long h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(this.b, this.e, this.k);
    }

    @NotNull
    public String i() {
        return this.k;
    }

    @NotNull
    public String j() {
        return this.e;
    }

    public double k() {
        return this.i / 1048576.0d;
    }

    public String l() {
        return this.h;
    }

    public int m() {
        return this.i;
    }

    public String n() {
        return this.d;
    }

    public String o() {
        return this.m;
    }

    public void p(String str) {
        this.g = str;
        this.o = koe.a(str);
    }

    public void q(String str) {
        this.f = str;
        this.n = koe.a(str);
    }

    public void r(String str) {
        this.j = str;
        this.k = znc.a(str, 100);
    }

    public void s(String str) {
        this.l = str;
        this.p = koe.a(str);
    }

    public void t(long j) {
        this.c = j;
    }

    public String toString() {
        return "MusicInfoBean{mMacAddress='" + this.b + "', mIndex='" + this.a + "', mId='" + this.c + "', mTitle='" + this.d + "', mLimitTitle='" + this.e + "', mArtist='" + this.f + "', mAlbum='" + this.g + "', mPath='" + this.h + "', mSize=" + this.i + ", mFileName='" + this.j + "', mLimitFileName='" + this.k + "', mFolder='" + this.l + "', mTitlePinyin='" + this.m + "', mArtistPinyin='" + this.n + "', mAlbumPinyin='" + this.o + "', mFolderPinyin='" + this.p + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(int i) {
        this.a = i;
    }

    public void v(@NotNull String str) {
        this.b = str;
    }

    public void w(String str) {
        this.h = str;
    }

    public void x(int i) {
        this.i = i;
    }

    public void y(String str) {
        String strTrim = str.trim();
        this.d = strTrim;
        this.m = koe.a(strTrim);
        this.e = zpl.c(strTrim, 127);
    }
}
