function searchLogs() {

    const errorType =
        document.getElementById("errorType").value;

    const application =
        document.getElementById("application").value;

    const priority =
        document.getElementById("priority").value;

    const keyword =
        document.getElementById("keyword").value;
    
    const timestamp =
        document.getElementById("timestamp").value;

console.log(timestamp);    

    console.log("Searching Logs...");

    console.log({
        errorType,
        application,
        priority,
        keyword
    });

    alert("Search functionality will connect to backend API.");
}

function resetFilters() {

document.getElementById("errorType").value = "";
document.getElementById("application").value = "";
document.getElementById("priority").value = "";
document.getElementById("timestamp").value = "";
document.getElementById("keyword").value = "";

    alert("Filters Reset");
}