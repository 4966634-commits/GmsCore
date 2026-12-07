package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import android.text.TextUtils;
import com.heytap.health.band.R$raw;
import com.heytap.health.band.cities.CityBean;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class xm4 {
    public static final String i;
    public static final String j;
    public SQLiteDatabase b;
    public Context c;
    public final int a = 1024;
    public String d = "zh_CN";
    public String e = "en_US";
    public String f = "hi_IN";
    public String g = "ta_IN";
    public String h = "te_IN";

    static {
        String packageName = jf8.a().getPackageName();
        i = packageName;
        StringBuilder sb = new StringBuilder();
        sb.append("/data");
        sb.append(Environment.getDataDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(packageName);
        sb.append(str);
        sb.append("databases");
        sb.append(str);
        j = sb.toString();
    }

    public xm4(Context context) {
        this.c = context;
    }

    public void a() {
        this.b.close();
        this.b = null;
    }

    public ArrayList<CityBean> b(String str) {
        Cursor cursorRawQuery;
        if (this.b == null) {
            g();
        }
        if (TextUtils.isEmpty(str)) {
            cursorRawQuery = this.b.rawQuery("select * from all_cities where locale =? and (city_id > 848 or city_id < 827) order by first_spell", new String[]{e()});
        } else {
            cursorRawQuery = this.b.rawQuery("select * from all_cities where locale =?  and (name like ? or full_spell like ? ) and (city_id > 848 or city_id < 827) order by first_spell", new String[]{e(), "%" + str + "%", str + "%"});
        }
        if (cursorRawQuery == null) {
            return null;
        }
        ArrayList<CityBean> arrayList = new ArrayList<>();
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(new CityBean(cursorRawQuery));
        }
        cursorRawQuery.close();
        a();
        return arrayList;
    }

    public String c(CityBean cityBean) {
        if (this.b == null) {
            g();
        }
        String string = "";
        if (cityBean == null) {
            return "";
        }
        Cursor cursorRawQuery = this.b.rawQuery("select name from all_cities where locale =?  and city_id =? ", new String[]{e(), cityBean.getCity_id() + ""});
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                string = cursorRawQuery.getString(0);
            }
            cursorRawQuery.close();
            a();
        }
        return string;
    }

    public String d(CityBean cityBean) {
        if (this.b == null) {
            g();
        }
        String string = "";
        if (cityBean == null) {
            return "";
        }
        Cursor cursorRawQuery = this.b.rawQuery("select name from all_cities where locale =?  and city_id =? ", new String[]{this.e, cityBean.getCity_id() + ""});
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                string = cursorRawQuery.getString(0);
            }
            cursorRawQuery.close();
            a();
        }
        return string;
    }

    public final String e() {
        String str;
        String strN = bra.n();
        str = this.e;
        strN.getClass();
        switch (strN) {
            case "en":
                return this.e;
            case "hi":
                return this.f;
            case "ta":
                return this.g;
            case "te":
                return this.h;
            case "zh":
                return this.d;
            default:
                return str;
        }
    }

    public final SQLiteDatabase f(String str) throws Resources.NotFoundException, IOException {
        try {
            if (!new File(str).exists()) {
                InputStream inputStreamOpenRawResource = this.c.getResources().openRawResource(R$raw.cities);
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = inputStreamOpenRawResource.read(bArr);
                    if (i2 <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
                fileOutputStream.close();
                inputStreamOpenRawResource.close();
            }
            return SQLiteDatabase.openOrCreateDatabase(str, (SQLiteDatabase.CursorFactory) null);
        } catch (FileNotFoundException unused) {
            f2b.g("Database", "File not found");
            return null;
        } catch (IOException unused2) {
            f2b.g("Database", "IO exception");
            return null;
        }
    }

    public final void g() {
        this.b = f(j + "/cities.db");
    }
}
