/* =========================================================
   SkillForge - Employee Skill & Resource Management Portal
   Main React Application
========================================================= */


/* =========================
   React Hooks
========================= */

const {
  useState,
  useEffect,
  useMemo,
  useCallback
} = React;


/* =========================
   API Configuration
========================= */

const API = "/api";

async function api(path, options = {}) {
  const response = await fetch(API + path, {
    headers: {
      "Content-Type": "application/json"
    },
    ...options
  });

  if (!response.ok) {
    throw new Error("API error");
  }

  return response.status === 204 ? null : response.json();
}


/* =========================
   Color Constants
========================= */

const DEPARTMENT_COLORS = {
  Engineering: "#6366f1",
  Design: "#ec4899",
  "Data Science": "#8b5cf6",
  DevOps: "#f59e0b",
  Marketing: "#10b981",
  Product: "#3b82f6"
};

const PRIORITY_COLORS = {
  high: "#ef4444",
  medium: "#f59e0b",
  low: "#10b981"
};

const STATUS_COLORS = {
  active: "#10b981",
  planning: "#3b82f6",
  completed: "#6b7280"
};


/* =========================
   Helper Functions
========================= */

function getInitials(name) {
  return name
    .split(" ")
    .map(part => part[0])
    .join("")
    .toUpperCase();
}

function getAvatarColor(name) {
  const colors = [
    "#6366f1",
    "#ec4899",
    "#8b5cf6",
    "#f59e0b",
    "#10b981",
    "#3b82f6",
    "#ef4444",
    "#14b8a6",
    "#f97316",
    "#84cc16"
  ];

  let hash = 0;

  for (let i = 0; i < name.length; i++) {
    hash = name.charCodeAt(i) + ((hash << 5) - hash);
  }

  return colors[Math.abs(hash) % colors.length];
}

function getSkillColor(proficiency) {
  if (proficiency >= 85) return "#10b981";
  if (proficiency >= 70) return "#6366f1";
  if (proficiency >= 50) return "#f59e0b";

  return "#ef4444";
}

function getCertificationStyle(status) {
  if (status === "active") {
    return {
      background: "#dcfce7",
      text: "#166534",
      dot: "#22c55e"
    };
  }

  if (status === "expiring") {
    return {
      background: "#fef3c7",
      text: "#92400e",
      dot: "#f59e0b"
    };
  }

  return {
    background: "#fee2e2",
    text: "#991b1b",
    dot: "#ef4444"
  };
}