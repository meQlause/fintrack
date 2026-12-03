package com.meqlause.fintrack.core.common.time

import java.time.Clock

/** DOC-03: production clock provider that reads the device clock in the device's default time zone. */
public class SystemClockProvider : ClockProvider {
    override fun clock(): Clock = Clock.systemDefaultZone()
}
