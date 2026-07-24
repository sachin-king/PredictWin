package com.king.predictwin

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.king.predictwin.databinding.ActivityMainBinding
import com.king.predictwin.databinding.BottomSheetSuccessBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Simple state holder for the currently selected prediction (UP / DOWN / null)
    private var selectedPrediction: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStaticData()
        setupPredictionToggle()
        setupSubmitButton()
    }

    /** Fill all the static / mock data required by the screen. */
    private fun setupStaticData() {
        // Gold price
        binding.tvGoldPrice.text = "₹7,245 / gram"

        // 7-Day Challenge progress
        val currentDay = 3
        val totalDays = 7
        binding.tvChallengeProgress.text = "Day $currentDay of $totalDays"
        binding.progressChallenge.max = totalDays
        binding.progressChallenge.progress = currentDay

        // Correct / Wrong / Streak
        binding.tvCorrectValue.text = "12"
        binding.tvWrongValue.text = "4"
        binding.tvStreakValue.text = "3"

        // Community sentiment
        val bullish = 68
        val bearish = 32
        binding.progressBullish.progress = bullish
        binding.progressBearish.progress = bearish
        binding.tvBullishPercent.text = "$bullish%"
        binding.tvBearishPercent.text = "$bearish%"
    }

    /** UP / DOWN selection — MaterialButtonToggleGroup already ensures only one can be active. */
    private fun setupPredictionToggle() {
        binding.toggleGroupPrediction.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                selectedPrediction = when (checkedId) {
                    binding.btnUp.id -> "UP"
                    binding.btnDown.id -> "DOWN"
                    else -> null
                }
                updateSubmitButtonState()
            }
        }
    }

    private fun updateSubmitButtonState() {
        binding.btnSubmit.isEnabled = selectedPrediction != null
    }

    private fun setupSubmitButton() {
        // Disabled until the user picks UP or DOWN
        binding.btnSubmit.isEnabled = false

        binding.btnSubmit.setOnClickListener {
            selectedPrediction?.let { prediction ->
                showSuccessBottomSheet(prediction)
            }
        }
    }

    /** Success bottom sheet shown after a prediction is submitted. */
    private fun showSuccessBottomSheet(prediction: String) {
        val dialog = BottomSheetDialog(this)
        val sheetBinding = BottomSheetSuccessBinding.inflate(LayoutInflater.from(this))

        sheetBinding.tvPredictionResult.text = "You predicted: $prediction"
        sheetBinding.tvSubtitle.text =
            "₹50 has been invested in Digital Gold based on your prediction."

        sheetBinding.btnClose.setOnClickListener { dialog.dismiss() }

        dialog.setContentView(sheetBinding.root)
        dialog.show()
    }
}