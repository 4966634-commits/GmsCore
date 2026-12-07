package com.oplus.aiunit.vision;

import com.heytap.health.network.api.request.AirPressureRequest;
import com.heytap.health.network.api.response.Altitude;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.workout.WorkoutProto$AltitudeResponse;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

/* loaded from: classes8.dex */
public class lz {
    public static /* synthetic */ void a(WorkoutProto$AltitudeResponse.Builder builder, Altitude.LevelItem levelItem) {
        builder.addTimestamp(levelItem.hourth);
        builder.addPressurePredict(levelItem.mslp);
        builder.addTemperature(levelItem.temp);
    }

    public ocd<BaseResponse<Altitude>> b(boolean z, double d, double d2) {
        AirPressureRequest airPressureRequest = new AirPressureRequest();
        if (z) {
            Locale locale = Locale.US;
            airPressureRequest.latitude = String.format(locale, "%.2f", Double.valueOf(d));
            airPressureRequest.longitude = String.format(locale, "%.2f", Double.valueOf(d2));
        }
        airPressureRequest.language = bra.c();
        return ((hcp) k3h.c(hcp.class)).a(airPressureRequest);
    }

    public void c(Altitude altitude, int i) {
        final WorkoutProto$AltitudeResponse.Builder builderNewBuilder = WorkoutProto$AltitudeResponse.newBuilder();
        if (altitude != null) {
            builderNewBuilder.setErrorCode(i);
            builderNewBuilder.setAirPressure(altitude.getSeaLevelPressure());
            List<Altitude.LevelItem> seaLevelPressureHourlyList = altitude.getSeaLevelPressureHourlyList();
            if (seaLevelPressureHourlyList != null && !seaLevelPressureHourlyList.isEmpty()) {
                seaLevelPressureHourlyList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.kz
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        lz.a(builderNewBuilder, (Altitude.LevelItem) obj);
                    }
                });
            }
        } else {
            builderNewBuilder.setErrorCode(i);
        }
        jz0.n().z(new MessageEvent(4, 14, builderNewBuilder.build().toByteArray()));
    }
}
