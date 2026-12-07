package com.heytap.health.watchpair.clause;

import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes2.dex */
public class a {

    @SerializedName("id")
    long a;

    @SerializedName("deviceType")
    int b;

    @SerializedName("model")
    String c;

    @SerializedName("systemVersion")
    String d;

    @SerializedName("langCode")
    String e;

    @SerializedName(DBDataCollection.CONTENT)
    String f;

    @SerializedName("contentType")
    int g;

    @SerializedName("version")
    long h;

    @SerializedName("validTime")
    long i;
}
