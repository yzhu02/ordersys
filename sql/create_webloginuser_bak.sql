USE ForeignTrade

--EXEC sp_revokedbaccess @name_in_db='ordersys_webuser'
--GO
--EXEC sp_droplogin @loginame='ordersys_webuser'
--GO

--EXEC sp_droprole 'supplier'
--GO
--EXEC sp_droprole 'customer'
--GO

EXEC sp_addlogin @loginame='ordersys_webuser', @passwd='ordersys_webuser', @defdb='ForeignTrade'
GO
EXEC sp_grantdbaccess @loginame='ordersys_webuser', @name_in_db='ordersys_webuser'
GO

EXEC sp_addrole 'supplier'
GO
EXEC sp_addrolemember 'supplier', 'ordersys_webuser'
GO

EXEC sp_addrole 'customer'
GO
EXEC sp_addrolemember 'customer', 'ordersys_webuser'
GO

-- Grant Supplier Access
GRANT SELECT ON suppliers TO supplier
GRANT SELECT ON purchase_orders TO supplier
GRANT SELECT ON purchase_order_detail TO supplier
GRANT UPDATE ON purchase_order_detail TO supplier
GRANT SELECT ON purchase_order_unfinished_update TO supplier
GRANT INSERT ON purchase_order_unfinished_update TO supplier
GRANT DELETE ON purchase_order_unfinished_update TO supplier
GRANT UPDATE ON purchase_order_unfinished_update TO supplier
GRANT SELECT ON update_info TO supplier
GRANT SELECT ON po_detail_intersupp_history TO supplier
GRANT SELECT ON storehouse_entry TO supplier
GRANT SELECT ON products TO supplier
GRANT SELECT ON product_detail TO supplier
GRANT SELECT ON bom TO supplier
GRANT SELECT ON out_inventory TO supplier
GRANT SELECT ON out_inventory_detail TO supplier
GRANT SELECT ON sample_out_inv TO supplier
GRANT SELECT ON sample_out_inv_detail TO supplier

GRANT SELECT ON export_orders TO supplier
GRANT SELECT ON export_order_detail TO supplier
GRANT SELECT ON out_transport TO supplier
GRANT SELECT ON out_transport_detail TO supplier

GRANT ALL ON export_order_ready_date TO supplier

-- Grant Customer Access
GRANT SELECT ON customers TO customer
GRANT SELECT ON export_orders TO customer
GRANT SELECT ON export_order_detail TO customer
GRANT SELECT ON out_transport TO customer
GRANT SELECT ON out_transport_detail TO customer
GRANT SELECT ON products TO customer
GRANT SELECT ON product_detail TO customer
GRANT SELECT ON bom TO customer
GRANT SELECT ON gathering TO customer
GRANT SELECT ON gathering_detail TO customer
GRANT SELECT ON customer_supplier TO customer
GRANT SELECT ON storehouse_entry TO customer
GRANT SELECT ON withdraw_goods TO customer
GRANT SELECT ON special_invoice TO customer
GRANT SELECT ON special_invoice_detail TO customer
GRANT SELECT ON gathering_detail_special TO customer