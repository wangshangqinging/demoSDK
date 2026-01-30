`<tr>`+
    `<td>${address.id}</td>`+
    `<td>${address.userId}</td>`+
    `<td>${address.realName}</td>`+
    `<td>${address.mobile}</td>`+
    `<td>${address.city}</td>`+
    `<td>${address.area}</td>`+
    `<td>${address.house}</td>`+
    `<td><font class="text-success">${address.isDefault}</font></td>`+
    `<td>`+
    `<div className="btn-group">`+
            `<a className="btn btn-xs btn-default" href="#!" title="编辑" data-toggle="tooltip"><i`+
                `className="mdi mdi-pencil"></i></a>`+
            `<a className="btn btn-xs btn-default" href="#!" title="查看" data-toggle="tooltip"><i`+
                `className="mdi mdi-eye"></i></a>`+
            `<a className="btn btn-xs btn-default" href="javascript:(0)" title="删除" onClick="deleteById(${address.id})"`+
                `data-toggle="tooltip"><i className="mdi mdi-window-close"></i></a>`+
        `</div>`+
    `</td>`+
`</tr>`

