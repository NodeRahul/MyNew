package com.example.futuredoc.ui.ai

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.futuredoc.databinding.FragmentAiBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AiFragment : Fragment() {

    private var _binding: FragmentAiBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AiViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // AI summarization flow: PDF text extraction result would be passed to this call.
        viewModel.summarize("Extracted PDF text from PdfRenderer/PDFBox pipeline.")

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            if (isLoading) binding.shimmer.startShimmer() else binding.shimmer.stopShimmer()
            binding.shimmer.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.summary.observe(viewLifecycleOwner) { result ->
            result ?: return@observe
            val output = buildString {
                appendLine("Summary: ${result.summary}")
                appendLine("\nKey Points:")
                result.keyPoints.forEach { appendLine("• $it") }
                appendLine("\nKeywords: ${result.keywords.joinToString()}")
                append("Reading time: ${result.readingTime}")
            }
            typeText(output)
        }

        binding.regenerateButton.setOnClickListener {
            viewModel.summarize("Regenerated summary request from current PDF.")
        }
    }

    private fun typeText(fullText: String) {
        // Typing effect to give futuristic AI assistant feel.
        binding.summaryText.text = ""
        val handler = Handler(Looper.getMainLooper())
        fullText.forEachIndexed { index, _ ->
            handler.postDelayed({ binding.summaryText.text = fullText.take(index + 1) }, (index * 12).toLong())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
