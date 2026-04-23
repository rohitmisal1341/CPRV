export const exportToCSV = (data, filename) => {
  if (!data || data.length === 0) return;

  const headers = Object.keys(data[0]);
  const csvContent = [
    headers.join(','),
    ...data.map(row => headers.map(header => {
      const value = row[header];
      const stringValue = value === null || value === undefined ? '' : String(value);
      return stringValue.includes(',') ? `"${stringValue}"` : stringValue;
    }).join(','))
  ].join('\n');

  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
  const link = document.createElement('a');
  const url = URL.createObjectURL(blob);
  link.setAttribute('href', url);
  link.setAttribute('download', `${filename}.csv`);
  link.style.visibility = 'hidden';
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
};

export const exportToJSON = (data, filename) => {
  if (!data || data.length === 0) return;

  const jsonContent = JSON.stringify(data, null, 2);
  const blob = new Blob([jsonContent], { type: 'application/json' });
  const link = document.createElement('a');
  const url = URL.createObjectURL(blob);
  link.setAttribute('href', url);
  link.setAttribute('download', `${filename}.json`);
  link.style.visibility = 'hidden';
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
};

export const printData = (data, title) => {
  const printWindow = window.open('', '', 'height=600,width=800');
  printWindow.document.write('<html><head><title>' + title + '</title>');
  printWindow.document.write('</head><body>');
  printWindow.document.write('<h1>' + title + '</h1>');
  printWindow.document.write('<table border="1" style="border-collapse: collapse; width: 100%;">');
  
  if (data.length > 0) {
    const headers = Object.keys(data[0]);
    printWindow.document.write('<thead><tr>');
    headers.forEach(header => {
      printWindow.document.write('<th style="padding: 10px; background: #f5f5f5;">' + header + '</th>');
    });
    printWindow.document.write('</tr></thead><tbody>');
    
    data.forEach(row => {
      printWindow.document.write('<tr>');
      headers.forEach(header => {
        printWindow.document.write('<td style="padding: 10px;">' + (row[header] || '') + '</td>');
      });
      printWindow.document.write('</tr>');
    });
  }
  
  printWindow.document.write('</tbody></table>');
  printWindow.document.write('</body></html>');
  printWindow.document.close();
  printWindow.print();
};
