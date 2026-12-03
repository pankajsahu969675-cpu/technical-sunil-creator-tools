package com.example.ui.navigation

object Routes {
  const val HOME = "home"
  const val ALL_TOOLS = "all_tools"
  const val TOOL_DETAIL = "tool/{toolId}"
  const val PLANNER = "planner"
  const val PDF_STORE = "pdf_store"
  const val CREATOR_LEARNING = "creator_learning"
  const val PREMIUM_SERVICES = "premium_services"
  const val MORE = "more"
  const val ABOUT = "about"
  const val CONTACT = "contact"
  const val PRIVACY = "privacy"
  const val TERMS = "terms"
  const val DISCLAIMER = "disclaimer"

  fun toolDetail(toolId: String) = "tool/$toolId"
}
