const c1 = "red"; 
const c2 = "purple"; 
const c3 = "green"; 
const c4 = "yellow";

// Pie Chart for showing income vs expense
new Chart(document.getElementById("pieChart"), {
  type: "pie",
  data: {
    labels: ["Income", "Expense"],
    datasets: [{
      data: [totalIncome, totalExpense],
      backgroundColor: [c3, c1] 
    }]
  }
});

// Doughnut chart for category spending
new Chart(document.getElementById("doughnutChart"), {
  type: "doughnut",
  data: {
    labels: categoryKeys,
    datasets: [{
      data: categoryValues,
      backgroundColor: [c1, c2, c3, c4]
    }]
  }
});

// bar chart for monthly distribution
new Chart(document.getElementById("barChart"), {
  type: "bar",
  data: {
    labels: monthlyLabels,
    datasets: [
      {
        label: "Income",
        data: monthlyIncome,
        backgroundColor: c3
      },
      {
        label: "Expense",
        data: monthlyExpense,
        backgroundColor: c1
      }
    ]
  }
});

