package com.kodetr.siagabencana.utils

import me.jerryhanks.timelineview.model.Status
import me.jerryhanks.timelineview.model.TimeLine

class MyTimeLine(status: Status, var content: String?) : TimeLine(status) {


    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as MyTimeLine

        if (content != other.content) return false

        return true
    }


    override fun hashCode(): Int {
        return if (content != null) content!!.hashCode() else 0
    }

    override fun toString(): String {
        return "MyTimeLine{content='$content'}"
    }
}