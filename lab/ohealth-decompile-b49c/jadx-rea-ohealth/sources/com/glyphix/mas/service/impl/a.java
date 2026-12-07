package com.glyphix.mas.service.impl;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.glyphix.mas.service.b;
import com.glyphix.mas.utils.GxLogger;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a extends b {
    private String e;

    public a(Context context) {
        super(context);
        this.e = "gx_".concat(a.class.getName());
    }

    @Override // com.glyphix.mas.service.b
    public boolean a(StatusBarNotification statusBarNotification) throws JSONException {
        Bundle bundle;
        CharSequence charSequence;
        CharSequence[] charSequenceArray;
        CharSequence charSequence2;
        GxLogger.getInstance().info(this.e, "whatsapp recv notice");
        try {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && (bundle = notification.extras) != null) {
                CharSequence charSequence3 = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE);
                String string = "";
                String string2 = charSequence3 != null ? charSequence3.toString() : "";
                Parcelable[] parcelableArray = bundle.getParcelableArray(NotificationCompat.EXTRA_MESSAGES);
                if (parcelableArray != null && parcelableArray.length > 0 && (charSequence2 = ((Bundle) parcelableArray[parcelableArray.length - 1]).getCharSequence(NotificationCompat.EXTRA_TEXT)) != null) {
                    string = charSequence2.toString();
                }
                if (string.isEmpty() && (charSequenceArray = bundle.getCharSequenceArray(NotificationCompat.EXTRA_TEXT_LINES)) != null && charSequenceArray.length > 0) {
                    string = charSequenceArray[charSequenceArray.length - 1].toString();
                }
                if (string.isEmpty() && (charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT)) != null) {
                    string = charSequence.toString();
                }
                GxLogger.getInstance().info(this.e, "receiverNotification: " + string2 + " | " + string);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", statusBarNotification.getKey());
                jSONObject.put("user", string2);
                jSONObject.put(DBDataCollection.CONTENT, string);
                GxLogger.getInstance().info(jSONObject.toString());
                a(this.c, jSONObject.toString());
                this.a.put(statusBarNotification.getKey(), statusBarNotification);
                return true;
            }
            GxLogger.getInstance().warning("notification or notification.extras is null");
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.glyphix.mas.service.b
    public void a(JSONObject jSONObject) throws PendingIntent.CanceledException {
        com.glyphix.mas.service.a aVar;
        String str;
        com.glyphix.mas.service.a aVar2;
        String str2;
        try {
            Notification.Action[] actionArr = this.a.get(jSONObject.getString("id")).getNotification().actions;
            if (actionArr != null) {
                for (Notification.Action action : actionArr) {
                    if (action.getRemoteInputs() != null) {
                        RemoteInput remoteInput = action.getRemoteInputs()[0];
                        String resultKey = remoteInput.getResultKey();
                        Bundle bundle = new Bundle();
                        bundle.putString(resultKey, jSONObject.getString(NotificationCompat.CATEGORY_MESSAGE));
                        Intent intent = new Intent();
                        RemoteInput.addResultsToIntent(new RemoteInput[]{remoteInput}, intent, bundle);
                        PendingIntent pendingIntent = action.actionIntent;
                        if (pendingIntent != null) {
                            try {
                                pendingIntent.send(this.d, 0, intent);
                                return;
                            } catch (PendingIntent.CanceledException unused) {
                                aVar2 = com.glyphix.mas.service.a.ReplyFailed;
                                str2 = "reply failed";
                            }
                        } else {
                            aVar2 = com.glyphix.mas.service.a.ReplyFailed;
                            str2 = "pendingIntent is null";
                        }
                        b.a(aVar2, str2, jSONObject.getString("replier"));
                    }
                }
                aVar = com.glyphix.mas.service.a.ReplyFailed;
                str = "remote intput is null";
            } else {
                aVar = com.glyphix.mas.service.a.ReplyFailed;
                str = "notification actions is null";
            }
            b.a(aVar, str, jSONObject.getString("replier"));
        } catch (Exception unused2) {
        }
    }
}
