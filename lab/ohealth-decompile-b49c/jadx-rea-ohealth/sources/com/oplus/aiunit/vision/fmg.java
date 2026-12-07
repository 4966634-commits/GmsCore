package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class fmg extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("record", 20);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.SINT32;
        m4cVar.a(new yk7("position_lat", 0, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type));
        m4cVar.a(new yk7("position_long", 1, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("altitude", 2, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.d.get(3).j.add(new dl7(78, false, 16, 5.0d, 500.0d));
        Profile$Type profile$Type3 = Profile$Type.UINT8;
        m4cVar.a(new yk7("heart_rate", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type3));
        m4cVar.a(new yk7("cadence", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.UINT32;
        m4cVar.a(new yk7("distance", 5, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, true, profile$Type4));
        m4cVar.a(new yk7(RecordCombinedLineChart.KEY_SPEED, 6, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type2));
        m4cVar.d.get(7).j.add(new dl7(73, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("power", 7, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type2));
        m4cVar.a(new yk7("compressed_speed_distance", 8, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(9).j.add(new dl7(6, false, 12, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(9).j.add(new dl7(5, true, 12, 16.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type5 = Profile$Type.SINT16;
        m4cVar.a(new yk7("grade", 9, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type5));
        m4cVar.a(new yk7(DBTableConstants.DBWeightBodyFatTable.RESISTANCE, 10, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("time_from_course", 11, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("cycle_length", 12, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        Profile$Type profile$Type6 = Profile$Type.SINT8;
        m4cVar.a(new yk7("temperature", 13, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type6));
        m4cVar.a(new yk7("speed_1s", 17, 2, 16.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("cycles", 18, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type3));
        m4cVar.d.get(16).j.add(new dl7(19, true, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("total_cycles", 19, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", true, profile$Type4));
        m4cVar.a(new yk7("compressed_accumulated_power", 28, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type2));
        m4cVar.d.get(18).j.add(new dl7(29, true, 16, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("accumulated_power", 29, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", true, profile$Type4));
        m4cVar.a(new yk7("left_right_balance", 30, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LEFT_RIGHT_BALANCE));
        m4cVar.a(new yk7("gps_accuracy", 31, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("vertical_speed", 32, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type5));
        m4cVar.a(new yk7("calories", 33, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type2));
        m4cVar.a(new yk7("vertical_oscillation", 39, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type2));
        m4cVar.a(new yk7("stance_time_percent", 40, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("stance_time", 41, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type2));
        m4cVar.a(new yk7("activity_type", 42, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_TYPE));
        m4cVar.a(new yk7("left_torque_effectiveness", 43, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("right_torque_effectiveness", 44, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("left_pedal_smoothness", 45, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("right_pedal_smoothness", 46, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("combined_pedal_smoothness", 47, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("time128", 48, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("stroke_type", 49, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STROKE_TYPE));
        m4cVar.a(new yk7("zone", 50, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("ball_speed", 51, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type2));
        m4cVar.a(new yk7("cadence256", 52, 132, 256.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type2));
        m4cVar.a(new yk7("fractional_cadence", 53, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type3));
        m4cVar.a(new yk7("total_hemoglobin_conc", 54, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type2));
        m4cVar.a(new yk7("total_hemoglobin_conc_min", 55, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type2));
        m4cVar.a(new yk7("total_hemoglobin_conc_max", 56, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type2));
        m4cVar.a(new yk7("saturated_hemoglobin_percent", 57, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type2));
        m4cVar.a(new yk7("saturated_hemoglobin_percent_min", 58, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type2));
        m4cVar.a(new yk7("saturated_hemoglobin_percent_max", 59, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type2));
        m4cVar.a(new yk7("device_index", 62, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
        m4cVar.a(new yk7("left_pco", 67, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type6));
        m4cVar.a(new yk7("right_pco", 68, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type6));
        m4cVar.a(new yk7("left_power_phase", 69, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type3));
        m4cVar.a(new yk7("left_power_phase_peak", 70, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type3));
        m4cVar.a(new yk7("right_power_phase", 71, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type3));
        m4cVar.a(new yk7("right_power_phase_peak", 72, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type3));
        m4cVar.a(new yk7("enhanced_speed", 73, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("enhanced_altitude", 78, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("battery_soc", 81, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("motor_power", 82, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type2));
        m4cVar.a(new yk7("vertical_ratio", 83, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("stance_time_balance", 84, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("step_length", 85, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type2));
        m4cVar.a(new yk7("cycle_length16", 87, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("absolute_pressure", 91, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Pa", false, profile$Type4));
        m4cVar.a(new yk7("depth", 92, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("next_stop_depth", 93, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("next_stop_time", 94, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("time_to_surface", 95, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("ndl_time", 96, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("cns_load", 97, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("n2_load", 98, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("respiration_rate", 99, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.d.get(68).j.add(new dl7(108, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("enhanced_respiration_rate", 108, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type2));
        Profile$Type profile$Type7 = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("grit", 114, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type7));
        m4cVar.a(new yk7("flow", 115, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type7));
        m4cVar.a(new yk7("current_stress", 116, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("ebike_travel_range", 117, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "km", false, profile$Type2));
        m4cVar.a(new yk7("ebike_battery_level", 118, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("ebike_assist_mode", 119, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "depends on sensor", false, profile$Type3));
        m4cVar.a(new yk7("ebike_assist_level_percent", 120, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("air_time_remaining", 123, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("pressure_sac", 124, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bar/min", false, profile$Type2));
        m4cVar.a(new yk7("volume_sac", 125, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "L/min", false, profile$Type2));
        m4cVar.a(new yk7("rmv", 126, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "L/min", false, profile$Type2));
        m4cVar.a(new yk7("ascent_rate", 127, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("po2", 129, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("core_temperature", 139, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type2));
    }

    public fmg() {
        super(zd7.b(20));
    }

    public void h(Float f) {
        f(2, 0, f, 65535);
    }

    public void i(Short sh) {
        f(4, 0, sh, 65535);
    }

    public void j(Float f) {
        f(5, 0, f, 65535);
    }

    public void k(Float f) {
        f(78, 0, f, 65535);
    }

    public void l(Float f) {
        f(73, 0, f, 65535);
    }

    public void m(Short sh) {
        f(3, 0, sh, 65535);
    }

    public void n(Integer num) {
        f(0, 0, num, 65535);
    }

    public void o(Integer num) {
        f(1, 0, num, 65535);
    }

    public void p(Integer num) {
        f(7, 0, num, 65535);
    }

    public void q(Float f) {
        f(6, 0, f, 65535);
    }

    public void r(Float f) {
        f(41, 0, f, 65535);
    }

    public void s(Float f) {
        f(84, 0, f, 65535);
    }

    public void t(Float f) {
        f(85, 0, f, 65535);
    }

    public void u(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }

    public void v(Float f) {
        f(39, 0, f, 65535);
    }

    public void w(Float f) {
        f(83, 0, f, 65535);
    }
}
