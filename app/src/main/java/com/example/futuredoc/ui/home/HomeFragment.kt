package com.example.futuredoc.ui.home

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.futuredoc.R
import com.example.futuredoc.databinding.FragmentHomeBinding
import com.example.futuredoc.ui.adapter.DocumentAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = DocumentAdapter { findNavController().navigate(R.id.aiFragment) }
        binding.documentRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.documentRecycler.adapter = adapter

        // Glass effect: background blur to simulate frosted acrylic cards.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            binding.documentRecycler.setRenderEffect(RenderEffect.createBlurEffect(18f, 18f, Shader.TileMode.DECAL))
        }

        viewModel.documents.observe(viewLifecycleOwner, adapter::submitList)
        binding.toolbar.setOnMenuItemClickListener(::onToolbarMenuClick)
    }

    private fun onToolbarMenuClick(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_settings || item.itemId == R.id.action_ai_settings) {
            findNavController().navigate(R.id.settingsFragment)
            return true
        }
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
