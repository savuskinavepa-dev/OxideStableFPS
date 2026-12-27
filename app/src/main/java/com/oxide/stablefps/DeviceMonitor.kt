package com.oxide.stablefps

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager

class DeviceMonitor(private val context: Context) {

    fun getRamInfo(): String {
        val manager =
            context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

        val info = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(info)

        val total = info.totalMem / 1024 / 1024
        val available = info.availMem / 1024 / 1024
        val used = total - available

        return "ОЗУ: $used МБ / $total МБ"
    }

    fun getBatteryTemperature(): String {
        val intent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val temperature = intent?.getIntExtra(
            BatteryManager.EXTRA_TEMPERATURE,
            -1
        ) ?: -1

        return if (temperature >= 0) {
            "Температура батареи: ${temperature / 10.0} °C"
        } else {
            "Температура недоступна"
        }
    }
}
