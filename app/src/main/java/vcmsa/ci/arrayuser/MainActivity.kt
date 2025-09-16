package vcmsa.ci.arrayuser

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var items = arrayOfNulls<String>(10)
    var currentindex = 0

    var inputitem: EditText? = null
    var outputText: TextView? = null
    var addButton: Button? = null
    var clearButton: Button? = null
    var displayButton: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inputitem = findViewById<View>(R.id.inputitem) as EditText
        outputText = findViewById<View>(R.id.outputText) as TextView
        addButton = findViewById<View>(R.id.addButton) as Button
        clearButton = findViewById<View>(R.id.clearButton) as Button
        displayButton = findViewById<View>(R.id.displayButton) as Button

        addButton!!.setOnClickListener {
            val item = inputitem!!.text.toString()
            if (item.isNotBlank() && currentindex < items.size) {
                items[currentindex] = item
                currentindex++
                inputitem!!.text?.clear()
                outputText!!.text ="Item Added :  Total Items = $currentindex"
            }
            else if(currentindex >=10){
                outputText!!.text ="Array is full. Clear items to add more."
            }else{
                outputText!!.text ="Please enter a valid item."
            }
        }
        clearButton!!.setOnClickListener{
            items.fill(null)
            currentindex = 0
            outputText?.text="All items cleared."
        }
        displayButton!!.setOnClickListener{
            if (currentindex >0 ){
                val displayItems= StringBuilder()
                for (i in 0 until currentindex){
                    displayItems.append("${items[i]}\n")
                }
                outputText!!.text = displayItems.toString()
            } else{
                outputText!!.text = "No items to display."
            }

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}