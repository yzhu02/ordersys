function clock() {
	var now = new Date();
	var year = now.getYear();
	var month = now.getMonth();
	var day = now.getDate();
	var hour = now.getHours();
	var minute = now.getMinutes();
	var seconds = now.getSeconds();
	
	month = month + 1;
	if (month < 10) month = "0" + month;
	if (day < 10) day = "0" + day;
	if (hour < 10) hour = "0" + hour;
	if (minute < 10) minute = "0" + minute;
	if (seconds < 10) seconds = "0" + seconds;
	document.all.clock.innerText = year + "-" + month + "-" + day + " " + hour + ":" + minute + ":" + seconds;
}
window.setInterval("clock()",1000);