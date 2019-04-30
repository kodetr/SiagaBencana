package com.kodetr.siagabencana

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.MenuItem
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import com.kodetr.siagabencana.utils.MyTimeLine
import kotlinx.android.synthetic.main.activity_information.*
import me.jerryhanks.timelineview.IndicatorAdapter
import me.jerryhanks.timelineview.interfaces.TimeLineViewCallback
import me.jerryhanks.timelineview.model.Status

class InformationActivity : AppCompatActivity() {

    private lateinit var adapter: IndicatorAdapter<MyTimeLine>
    private lateinit var timeLines : MutableList<MyTimeLine>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_information)

        title = "Siaga Bencana"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        when {
            intent.getIntExtra("list", 0) == 0 -> {
                timeLines = mutableListOf<MyTimeLine>()
                        .apply {
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_1A)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_2A)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_3A)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_4A)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_5A)))
                        }
            }
            intent.getIntExtra("list", 0) == 1 -> {
                timeLines = mutableListOf<MyTimeLine>()
                        .apply {
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_1B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_2B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_3B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_4B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_5B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_6B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_7B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_8B)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_9B)))
                        }
            }
            else -> {
                timeLines = mutableListOf<MyTimeLine>()
                        .apply {
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_1C)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_2C)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_3C)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_4C)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_5C)))
                            add(MyTimeLine(Status.COMPLETED, getString(R.string.content_6C)))
                        }
            }
        }


        adapter = IndicatorAdapter(mutableListOf(), this, object : TimeLineViewCallback<MyTimeLine> {
            override fun onBindView(model: MyTimeLine, container: FrameLayout, position: Int): View {
                val view = layoutInflater
                        .inflate(R.layout.items_information,
                                container, false)

                (view.findViewById<TextView>(R.id.tv_content)).text = model.content
                return view
            }
        })
        timelineView.setIndicatorAdapter(adapter)
        adapter.swapItems(timeLines)
    }

    override fun onOptionsItemSelected(item: MenuItem?): Boolean {
        val id = item!!.itemId
        if (id == android.R.id.home) {
            finish()
        }

        return super.onOptionsItemSelected(item)
    }
}
