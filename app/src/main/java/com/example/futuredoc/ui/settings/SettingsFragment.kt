package com.example.futuredoc.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.futuredoc.databinding.FragmentSettingsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.darkModeToggle.setOnCheckedChangeListener { _, checked -> viewModel.darkMode.value = checked }
        binding.animationSpeed.setOnSeekBarChangeListener(SimpleSeekBarListener { value -> viewModel.animationSpeed.value = value })
        binding.liquidToggle.setOnCheckedChangeListener { _, checked -> viewModel.liquidEnabled.value = checked }
        binding.autoSummaryToggle.setOnCheckedChangeListener { _, checked -> viewModel.autoSummary.value = checked }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
